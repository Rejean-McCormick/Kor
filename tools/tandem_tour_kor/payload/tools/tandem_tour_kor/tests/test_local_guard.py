"""Offline Kor Koali bridge security regression tests."""
from __future__ import annotations
import ast
import argparse
from types import SimpleNamespace
from urllib.parse import urlsplit
import os
import sys
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

ROOT = Path(__file__).resolve().parents[3]
# Load just the independent guard functions: the local development script itself
# requires optional Kor runtime dependencies unavailable in some Windows Pythons.
source = (ROOT / 'scripts' / 'koali_service.py').read_text(encoding='utf-8')
module = ast.parse(source)
functions = {'_local_orgo_origin', '_require_local_listener', 'bind_local_orgo', 'main'}
nodes = [node for node in module.body if isinstance(node, (ast.FunctionDef, ast.AsyncFunctionDef)) and node.name in functions]
assert len(nodes) == 4
namespace = {'os': os, 'urlsplit': urlsplit, 'argparse': argparse, 'Path': Path}
exec(compile(ast.Module(body=nodes, type_ignores=[]), '<local-guard-functions>', 'exec'), namespace)
mod = SimpleNamespace(**namespace)

class LocalBridgeTests(unittest.TestCase):
    def test_good_local_origins(self):
        self.assertEqual(mod._local_orgo_origin('http://127.0.0.1:4303/'), 'http://127.0.0.1:4303')
        self.assertEqual(mod._local_orgo_origin('http://localhost:4303'), 'http://localhost:4303')
        self.assertEqual(mod._local_orgo_origin('http://[::1]:4303'), 'http://[::1]:4303')

    def test_remote_and_parser_tricks_rejected(self):
        values = [
            'http://127.0.0.1:4303@evil.example', 'http://127.0.0.1:4303.evil.example',
            'http://localhost:4303@evil.example', 'https://127.0.0.1:4303',
            'http://0.0.0.0:4303', 'http://192.168.1.4:4303',
            'http://127.0.0.1:4303/redirect', 'http://127.0.0.1:4303/?x=y',
            'http://127.0.0.1:4303/#frag', 'http://127.0.0.1',
            'http://127.0.0.1:99999', 'http://user:pass@127.0.0.1:4303',
            'http://127.0.0.1:4303\\@evil.example',
        ]
        for value in values:
            with self.subTest(value=value), self.assertRaises(RuntimeError):
                mod._local_orgo_origin(value)

    def test_local_listeners_only(self):
        for host in ('127.0.0.1', 'localhost', '::1'):
            mod._require_local_listener(host)
        for host in ('0.0.0.0', '::', '192.168.1.10', 'example.com', ''):
            with self.subTest(host=host), self.assertRaises(RuntimeError):
                mod._require_local_listener(host)

    def test_bridge_refuses_attacker_url_before_request(self):
        with patch.dict(os.environ, {
            'KOALI_KOR_AUTO_BIND_ORGO': 'true',
            'ORGO_BASE_URL': 'http://127.0.0.1:4303@outside.example',
        }, clear=True):
            with self.assertRaises(RuntimeError):
                mod.bind_local_orgo(timeout_seconds=0.1)

    def test_bad_host_fails_before_credential_generation(self):
        with tempfile.TemporaryDirectory() as d:
            with patch.object(sys, 'argv', ['koali_service.py', '--host', '0.0.0.0', '--runtime-dir', d]):
                with self.assertRaises(RuntimeError):
                    mod.main()
            self.assertEqual(list(Path(d).iterdir()), [])

    def test_secrets_excluded_from_both_contexts(self):
        git = (ROOT / '.gitignore').read_text()
        docker = (ROOT / '.dockerignore').read_text()
        smart = (ROOT / '.smartignore').read_text()
        for pattern in ('.koali-runtime', '.pytest_tmp'):
            self.assertIn(pattern, git)
            self.assertIn(pattern, docker)
            self.assertIn(pattern, smart)

if __name__ == '__main__':
    unittest.main()
