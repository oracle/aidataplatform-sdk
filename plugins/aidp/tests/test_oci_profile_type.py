# Copyright (c) 2026, Oracle and/or its affiliates.
# Licensed under the Universal Permissive License v 1.0 as shown at https://oss.oracle.com/licenses/upl/
from __future__ import annotations

import contextlib
import importlib.util
import io
import json
import os
import sys
import tempfile
import unittest
from pathlib import Path
from unittest import mock


REPO_ROOT = Path(__file__).resolve().parents[3]
SCRIPT = REPO_ROOT / "plugins/aidp/codex/skills/aidp-setup-local/scripts/oci_profile_type.py"

TOKEN_DEFAULT = "[DEFAULT]\nsecurity_token_file=t\nkey_file=k\nfingerprint=f\ntenancy=x\nregion=r\n"
API_KEY_SECTION = "user=u\nkey_file=k\nfingerprint=f\ntenancy=x\nregion=r\n"


def load_module():
    spec = importlib.util.spec_from_file_location("oci_profile_type", SCRIPT)
    module = importlib.util.module_from_spec(spec)
    sys.modules[spec.name] = module
    spec.loader.exec_module(module)
    return module


class OciProfileTypeTest(unittest.TestCase):
    def setUp(self) -> None:
        self.temp_dir = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp_dir.cleanup)
        self.module = load_module()
        self.config = Path(self.temp_dir.name) / "config"

    def kind(self, profile: str, text: str) -> str:
        self.config.write_text(text)
        return self.module.profile_type(profile, str(self.config))

    def test_api_key_profile_inheriting_a_token_file_is_api_key(self) -> None:
        self.assertEqual(self.kind("APIKEY", TOKEN_DEFAULT + "[APIKEY]\n" + API_KEY_SECTION), "api_key")

    def test_own_token_file_is_security_token(self) -> None:
        text = TOKEN_DEFAULT + "[AIDPCLI]\nsecurity_token_file=t\nkey_file=k\nfingerprint=f\ntenancy=x\nregion=r\n"
        self.assertEqual(self.kind("AIDPCLI", text), "security_token")
        self.assertEqual(self.kind("DEFAULT", text), "security_token")

    def test_api_key_default_profile_is_api_key(self) -> None:
        self.assertEqual(self.kind("DEFAULT", "[DEFAULT]\n" + API_KEY_SECTION), "api_key")

    def test_profile_inheriting_api_key_user_is_api_key(self) -> None:
        self.assertEqual(self.kind("P", "[DEFAULT]\n" + API_KEY_SECTION + "[P]\nregion=r\n"), "api_key")

    def test_profile_without_either_method_is_other(self) -> None:
        self.assertEqual(self.kind("P", "[P]\nregion=r\n"), "other")

    def test_missing_profile_and_missing_file(self) -> None:
        self.assertEqual(self.kind("AIDPCLI", TOKEN_DEFAULT), "missing")
        self.assertEqual(self.module.profile_type("X", str(self.config) + ".absent"), "missing")

    def test_non_utf8_value_bytes_do_not_block_the_check(self) -> None:
        # A config saved with a Windows ANSI code page, with a CRLF line ending.
        self.config.write_bytes(b"[APIKEY]\r\nuser=caf\xe9\r\nkey_file=k\r\nfingerprint=f\r\n")
        self.assertEqual(self.module.profile_type("APIKEY", str(self.config)), "api_key")

    def test_denied_config_access_is_unreadable(self) -> None:
        with mock.patch.object(self.module.Path, "is_file", side_effect=PermissionError("denied")):
            self.assertEqual(self.module.profile_type("APIKEY", str(self.config)), "unreadable")

    def test_unparsable_config_is_unreadable(self) -> None:
        self.assertEqual(self.kind("P", "not an ini line\n"), "unreadable")

    def test_env_config_file_is_used_and_values_are_never_printed(self) -> None:
        self.config.write_text(TOKEN_DEFAULT + "[APIKEY]\nuser=secret-user-value\nkey_file=k\nfingerprint=f\n")
        output = io.StringIO()
        with mock.patch.dict(os.environ, {"OCI_CLI_CONFIG_FILE": str(self.config)}), mock.patch.object(
            sys, "argv", ["oci_profile_type.py", "--profile", "APIKEY"]
        ), contextlib.redirect_stdout(output):
            self.module.main()
        self.assertEqual(json.loads(output.getvalue()), {"profile": "APIKEY", "profileType": "api_key"})
        self.assertNotIn("secret-user-value", output.getvalue())


if __name__ == "__main__":
    unittest.main()
