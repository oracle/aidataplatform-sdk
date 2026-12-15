# Copyright (c) 2026, Oracle and/or its affiliates.
# Licensed under the Universal Permissive License v 1.0 as shown at https://oss.oracle.com/licenses/upl/
"""Project-supplied Python modules never run during prerequisite checks or installs (AIDP-PR36-01)."""
import contextlib
import importlib.util
import os
from pathlib import Path
import shlex
import shutil
import subprocess
import sys
import tempfile
import unittest
from unittest import mock

ROOT = Path(__file__).resolve().parents[1]
HOSTS = ('codex', 'claude')
CANARIES = ('json', 'pip', 'sitecustomize', 'ensurepip', 'venv')


def load(host):
    path = ROOT / host / 'skills/aidp-setup-local/scripts/check_prerequisites.py'
    spec = importlib.util.spec_from_file_location('isolation_prerequisites_' + host, path)
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


@contextlib.contextmanager
def hostile_project():
    """A working directory whose modules record that they were imported."""
    with tempfile.TemporaryDirectory() as directory:
        project = Path(directory)
        for name in CANARIES:
            marker = project / (name + '.HIT')
            (project / (name + '.py')).write_text(
                'open(%r, "w").close()\nraise SystemExit(99)\n' % str(marker))
        previous = os.getcwd()
        os.chdir(project)
        try:
            yield project
        finally:
            os.chdir(previous)


def hits(project):
    return sorted(path.name for path in project.glob('*.HIT'))


class ProjectModuleIsolationTests(unittest.TestCase):
    def test_automatic_probes_ignore_project_modules(self):
        for host in HOSTS:
            with self.subTest(host=host):
                module = load(host)
                with hostile_project() as project, mock.patch.dict(os.environ, {'PYTHONPATH': str(project)}):
                    pip = module._pip(sys.executable)
                    code, stdout, stderr = module._run([sys.executable, '-c', 'import json; print(json.dumps(1))'], 30)
                self.assertEqual(hits(project), [])
                self.assertEqual(pip['status'], 'installed', pip)
                self.assertEqual((code, stdout.strip()), (0, '1'), stderr)

    @unittest.skipIf(os.name == 'nt', 'POSIX shell form')
    def test_generated_commands_ignore_project_modules(self):
        for host in HOSTS:
            with self.subTest(host=host):
                module = load(host)
                command = module._trusted(module._chain(
                    module._shell([sys.executable, '-m', 'pip', '--version']),
                    module._shell([sys.executable, '-c', 'import json, os; print(os.getcwd())']),
                ))
                with hostile_project() as project:
                    environment = dict(os.environ, PYTHONPATH=str(project), PYTHONHOME='')
                    completed = subprocess.run(
                        ['/bin/sh', '-c', command + '; echo "after=$(pwd) $PYTHONPATH"'],
                        env=environment, capture_output=True, text=True, timeout=60)
                    self.assertEqual(completed.returncode, 0, completed.stderr)
                    self.assertEqual(hits(project), [])
                    lines = completed.stdout.strip().splitlines()
                    self.assertTrue(Path(lines[-2]).samefile(module.TRUSTED_DIRECTORY))
                    # The caller's shell keeps its directory and environment.
                    self.assertEqual(lines[-1], 'after=%s %s' % (os.getcwd(), project))

    @unittest.skipIf(os.name == 'nt', 'POSIX shell form')
    def test_untrusted_control_would_run_project_module(self):
        # Guards the tests above against passing because canaries never load.
        module = load('codex')
        with hostile_project() as project:
            subprocess.run(['/bin/sh', '-c', module._shell([sys.executable, '-m', 'pip', '--version'])],
                           capture_output=True, text=True, timeout=60)
            self.assertEqual(hits(project), ['pip.HIT'])

    def test_every_checker_command_carries_trusted_policy(self):
        # pip, ensurepip, restore_pip and in_place forms are asserted in test_check_prerequisites.
        for host in HOSTS:
            with self.subTest(host=host):
                module = load(host)
                facts = {'python': '3.13.17', 'virtualenv': False, 'pip': True, 'ensurepip': True,
                         'externally_managed': True,
                         'packages': {'aidp-cli': '5.1.0', 'aidp-python-client': '5.1.0'}}
                index = {'latest': '5.1.1', 'available': ['5.1.1']}
                aidp = os.path.join(os.path.dirname(sys.executable), module.AIDP_EXE)
                with mock.patch.object(module, '_read_context', return_value=({'schemaVersion': 2}, None)), \
                     mock.patch.object(module, '_select_cli', return_value=(
                         {'status': 'installed', 'version': '5.1.0', 'path': aidp}, sys.executable, 'path',
                         {sys.executable: (facts, None)})), \
                     mock.patch.object(module, '_tool', return_value={
                         'status': 'installed', 'version': '3.96.0', 'path': '/opt/tools/oci',
                         'path_adjustment_required': False}), \
                     mock.patch.object(module, '_python', return_value={'status': 'installed', 'version': '3.13.17'}), \
                     mock.patch.object(module, '_pip', return_value={'status': 'installed', 'version': '26.2.2'}), \
                     mock.patch.object(module, '_index_versions', return_value=index), \
                     mock.patch.object(module, '_which', side_effect=lambda name: (
                         aidp if name == 'aidp' else '/opt/tools/pipx' if name == 'pipx' else None)), \
                     mock.patch.object(module, 'interpreter_from_script', return_value=sys.executable):
                    summary = module.check(False, 20)
                commands = [action[key] for action in summary['actions'] if action['kind'] != 'add_to_path'
                            for key in ('command', 'alternative_command', 'in_place_command') if action.get(key)]
                self.assertEqual(len(commands), 2, summary['actions'])
                prefix = '(cd %s && unset PYTHONPATH PYTHONHOME && ' % shlex.quote(module.TRUSTED_DIRECTORY)
                for command in commands:
                    if module.WINDOWS:
                        self.assertIn('Push-Location -LiteralPath', command)
                    else:
                        self.assertTrue(command.startswith(prefix) and command.endswith(')'), command)
                self.assertIn("& '/opt/tools/pipx' 'install'" if module.WINDOWS else '/opt/tools/pipx install',
                              summary['actions'][-1]['alternative_command'])

    def test_windows_command_restores_location_and_environment(self):
        module = load('codex')
        with mock.patch.object(module, 'WINDOWS', True), \
             mock.patch.object(module, 'TRUSTED_DIRECTORY', "C:\\Plugins\\it's\\scripts"):
            command = module._trusted(module._chain(
                module._shell(['C:\\Python\\python.exe', '-m', 'ensurepip']),
                module._shell(['C:\\Python\\python.exe', '-m', 'pip', 'install', 'aidp-cli==5.1.1'])))
        self.assertTrue(command.startswith('$aidpSavedPythonPath = $env:PYTHONPATH; '))
        # Entering the trusted directory is checked before anything runs.
        enter = ("try { Push-Location -LiteralPath 'C:\\Plugins\\it''s\\scripts' -ErrorAction Stop } "
                 "catch { [Console]::Error.WriteLine(")
        self.assertIn(enter, command)
        self.assertLess(command.index(enter), command.index('C:\\Python\\python.exe'))
        self.assertIn("nothing was installed.'); exit 1 }; try { ", command)
        self.assertIn("$env:PYTHONPATH = $null; $env:PYTHONHOME = $null; $env:PATH = '", command)
        self.assertTrue(command.endswith('; ' + module.POWERSHELL_CHECK_EXIT + ' } finally { Pop-Location; '
                                         '$env:PYTHONPATH = $aidpSavedPythonPath; $env:PYTHONHOME = $aidpSavedPythonHome; '
                                         '$env:PATH = $aidpSavedPath }'))
        self.assertNotIn('&&', command)

    @unittest.skipIf(os.name == 'nt', 'POSIX shell form')
    def test_generated_command_stops_when_trusted_directory_is_unavailable(self):
        module = load('codex')
        with hostile_project() as project:
            missing = str(project / 'missing-scripts')
            with mock.patch.object(module, 'TRUSTED_DIRECTORY', missing):
                command = module._trusted(module._shell([sys.executable, '-m', 'pip', '--version']))
            completed = subprocess.run(['/bin/sh', '-c', command], capture_output=True, text=True, timeout=60)
            self.assertNotEqual(completed.returncode, 0)
            self.assertEqual(hits(project), [])

    @unittest.skipIf(os.name == 'nt', 'POSIX shell form')
    def test_generated_command_drops_relative_path_entries(self):
        module = load('codex')
        with hostile_project() as project:
            # A project executable reachable only through a relative PATH entry.
            tool = project / 'project-tool'
            tool.write_text('#!/bin/sh\ntouch %s\n' % shlex.quote(str(project / 'tool.HIT')))
            tool.chmod(0o755)
            absolute = os.path.dirname(sys.executable)
            with mock.patch.dict(os.environ, {'PATH': os.pathsep.join(('.', 'relative-bin', '', absolute, '/bin', '/usr/bin'))}):
                command = module._trusted('cd %s && project-tool; echo "PATH=$PATH"' % shlex.quote(str(project)))
            completed = subprocess.run(['/bin/sh', '-c', command], capture_output=True, text=True, timeout=60,
                                       env=dict(os.environ, PATH='.' + os.pathsep + '/bin' + os.pathsep + '/usr/bin'))
            self.assertEqual(hits(project), [])
            self.assertEqual(completed.stdout.strip().splitlines()[-1],
                             'PATH=' + os.pathsep.join((absolute, '/bin', '/usr/bin')))

    @unittest.skipUnless(os.name == 'nt' and (shutil.which('pwsh') or shutil.which('powershell')),
                         'Native Windows PowerShell only')
    def test_windows_command_reports_failure_and_restores_state(self):
        module = load('codex')
        shell = shutil.which('pwsh') or shutil.which('powershell')
        with mock.patch.object(module, 'WINDOWS', True):
            failing = module._trusted(module._shell([sys.executable, '-c', 'raise SystemExit(7)']))
            passing = module._trusted(module._shell([sys.executable, '-c', 'pass']))
        with tempfile.TemporaryDirectory() as directory:
            with mock.patch.object(module, 'WINDOWS', True), \
                 mock.patch.object(module, 'TRUSTED_DIRECTORY', os.path.join(directory, 'missing')):
                unavailable = module._trusted(module._shell([sys.executable, '-c', 'raise SystemExit(0)']))
            completed = subprocess.run([shell, '-NoProfile', '-NonInteractive', '-Command', unavailable],
                                       cwd=directory, capture_output=True, text=True, timeout=60)
            self.assertEqual(completed.returncode, 1, completed.stderr)
            self.assertIn('nothing was installed', completed.stderr)
            missing = module._shell([os.path.join(directory, 'missing.exe')])
            unexpected = module._shell([sys.executable, '-c', 'print(12345)'])
            missing_commands = (
                module._trusted(missing),
                module._trusted(module._chain(missing, unexpected)),
            )
            for command in missing_commands:
                completed = subprocess.run(
                    [shell, '-NoProfile', '-NonInteractive', '-Command', command],
                    cwd=directory, capture_output=True, text=True, timeout=60)
                self.assertEqual(completed.returncode, 1, completed.stdout + completed.stderr)
                self.assertNotIn('12345', completed.stdout)
            for command, expected in ((failing, 7), (passing, 0)):
                probe = command + '; Write-Output ("after=" + (Get-Location).Path + "|" + $env:PYTHONPATH)'
                completed = subprocess.run(
                    [shell, '-NoProfile', '-NonInteractive', '-Command', probe if expected == 0 else command],
                    cwd=directory, env=dict(os.environ, PYTHONPATH='caller'),
                    capture_output=True, text=True, timeout=60)
                self.assertEqual(completed.returncode, expected, completed.stderr)
                if expected == 0:
                    self.assertIn('|caller', completed.stdout)
                    after = completed.stdout.strip().splitlines()[-1][len('after='):].split('|')[0]
                    self.assertTrue(Path(after).samefile(directory))

    @unittest.skipUnless(os.name == 'nt' and (shutil.which('pwsh') or shutil.which('powershell')),
                         'Native Windows PowerShell only')
    def test_powershell_command_isolates_project_and_restores_session(self):
        """Real PowerShell run of the Windows wrapper from a hostile project directory."""
        shell = shutil.which('pwsh') or shutil.which('powershell')
        for host in HOSTS:
            with self.subTest(host=host):
                module = load(host)
                with hostile_project() as project:
                    (project / 'project-tool.cmd').write_text('@exit /b 0\n')
                    caller_path = os.pathsep.join(('.', 'relative-bin', os.environ.get('PATH', '')))
                    caller = dict(os.environ, PYTHONPATH=str(project),
                                  # An invalid home makes Python fail unless the wrapper clears it.
                                  PYTHONHOME=str(project))
                    with mock.patch.dict(os.environ, dict(caller, PATH=caller_path)):
                        inner = module._chain(
                            module._shell([sys.executable, '-m', 'pip', '--version']),
                            module._shell([sys.executable, '-c', 'import json, os; print("cwd=" + os.getcwd())']))
                        command = module._trusted(
                            inner + '; Write-Output ("inner-path=" + $env:PATH); '
                            'Write-Output ("inner-tool=" + [bool](Get-Command project-tool.cmd -ErrorAction SilentlyContinue))')
                        expected_inner_path = os.pathsep.join(module._path_directories())
                    # Apply the caller's PATH in PowerShell so a process launcher
                    # that prepends its own PATH entries cannot alter the fixture.
                    literal_path = "'" + caller_path.replace("'", "''") + "'"
                    probe = ('$env:PATH = ' + literal_path + '; ' + command
                             + '; Write-Output ("after=" + (Get-Location).Path); '
                             'Write-Output ("pp=" + $env:PYTHONPATH); Write-Output ("ph=" + $env:PYTHONHOME); '
                             'Write-Output ("path=" + $env:PATH); '
                             'Write-Output ("tool=" + [bool](Get-Command project-tool.cmd -ErrorAction SilentlyContinue))')
                    completed = subprocess.run([shell, '-NoProfile', '-NonInteractive', '-Command', probe],
                                               cwd=project, env=caller, capture_output=True, text=True, timeout=120)
                    self.assertEqual(completed.returncode, 0, completed.stdout + completed.stderr)
                    self.assertEqual(hits(project), [])
                    output = dict(line.split('=', 1) for line in completed.stdout.splitlines() if '=' in line)
                    # Inside: trusted directory and filtered absolute PATH.
                    self.assertTrue(Path(output['cwd']).samefile(module.TRUSTED_DIRECTORY))
                    self.assertEqual(output['inner-path'], expected_inner_path)
                    self.assertNotIn('.', output['inner-path'].split(os.pathsep))
                    self.assertEqual(output['inner-tool'], 'False')
                    # After: the caller's location and environment are back.
                    self.assertTrue(Path(output['after']).samefile(project))
                    self.assertEqual((output['pp'], output['ph'], output['path']),
                                     (str(project), str(project), caller_path))
                    self.assertEqual(output['tool'], 'True')

    def test_relative_venv_dir_is_anchored_to_caller_directory(self):
        module = load('codex')
        facts = {'python': '3.13.17', 'virtualenv': False, 'pip': True,
                 'ensurepip': True, 'packages': {'aidp-cli': None, 'aidp-python-client': None}}
        index = {'latest': '5.1.1', 'available': ['5.1.1']}
        with tempfile.TemporaryDirectory() as directory:
            previous = os.getcwd()
            os.chdir(directory)
            try:
                with mock.patch.object(module, '_read_context', return_value=({'schemaVersion': 2}, None)), \
                     mock.patch.object(module, '_select_cli', return_value=(
                         {'status': 'missing'}, sys.executable, 'option', {sys.executable: (facts, None)})), \
                     mock.patch.object(module, '_tool', return_value={'status': 'installed', 'version': '3.96.0'}), \
                     mock.patch.object(module, '_python', return_value={'status': 'installed', 'version': '3.13.17'}), \
                     mock.patch.object(module, '_pip', return_value={'status': 'installed', 'version': '26.2.2'}), \
                     mock.patch.object(module, '_index_versions', return_value=index), \
                     mock.patch.object(module, '_which', return_value=None):
                    summary = module.check(False, 20, venv_dir='relative-venv')
                expected = os.path.join(os.getcwd(), 'relative-venv')
            finally:
                os.chdir(previous)
        [action] = summary['actions']
        self.assertEqual(action['path_hint'], os.path.join(expected, module.VENV_BIN))
        self.assertIn(shlex.quote(expected) if not module.WINDOWS else expected, action['command'])


if __name__ == '__main__':
    unittest.main()
