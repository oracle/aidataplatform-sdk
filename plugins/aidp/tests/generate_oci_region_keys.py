"""Refresh the Codex and Claude region references with the selected OCI realm."""

import argparse
import json
import subprocess
from datetime import date
from pathlib import Path


PLUGIN_DIR = Path(__file__).resolve().parents[1]
REFERENCE_PATH = Path("skills/aidp-setup-local/references/oci-region-keys.json")


def merge_reference(reference, live_regions):
    # Updating an existing dict key keeps its position. New keys append in sorted order.
    previous = reference["regionKeys"]
    merged = previous.copy()
    merged.update(sorted(live_regions.items()))
    if merged == previous:
        return reference
    return {**reference, "generated": date.today().isoformat(), "regionKeys": merged}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--profile", default="AIDPCLI", help="OCI profile (default: %(default)s)")
    args = parser.parse_args()

    try:
        result = subprocess.run(
            [
                "oci", "iam", "region", "list",
                "--profile", args.profile,
                "--auth", "security_token",
                "--query", "sort_by(data, &key)[].{key:key, name:name}",
                "--output", "json",
            ],
            check=True,
            stdout=subprocess.PIPE,
            text=True,
            timeout=60,
        )
        rows = json.loads(result.stdout)
        if not isinstance(rows, list) or not rows:
            raise ValueError("Expected a non-empty list of OCI regions")

        regions = {}
        for row in rows:
            if not isinstance(row, dict) or any(
                not isinstance(row.get(field), str) or not row[field].strip()
                for field in ("key", "name")
            ):
                raise ValueError("Each OCI region must have a non-empty key and name")
            key = row["key"].lower()
            if key in regions:
                raise ValueError(f"Duplicate OCI region key: {key}")
            regions[key] = row["name"]

        paths = [PLUGIN_DIR / host / REFERENCE_PATH for host in ("codex", "claude")]
        references = {path: json.loads(path.read_text(encoding="utf-8")) for path in paths}
        for path, reference in references.items():
            updated = merge_reference(reference, regions)
            if updated is reference:
                print(f"Already up to date: {path}")
                continue
            path.write_text(json.dumps(updated, indent=2) + "\n", encoding="utf-8")
            print(f"Updated {path}")
    except subprocess.CalledProcessError as exc:
        parser.exit(1, f"OCI region list failed with exit code {exc.returncode}\n")
    except (OSError, ValueError, subprocess.TimeoutExpired) as exc:
        parser.exit(1, f"Could not generate OCI region keys: {exc}\n")


if __name__ == "__main__":
    main()
