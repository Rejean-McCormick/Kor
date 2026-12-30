import json
import os
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

from kor_service.auth import Principal
from kor_service.ik import load_binding

ROOT = Path(__file__).resolve().parents[1]


def envelope(org, task='00000000-0000-4000-8000-000000000001', report='Checkpoint from Kor'):
    return {
        'specversion': 'ik/1.1',
        'id': '01J00000000000000000000077',
        'class': 'command',
        'time': '2026-10-03T12:00:00Z',
        'profile': {'id': 'orgo.work.status.submit', 'version': '1.1.0'},
        'source': {'system': 'kor', 'instance': 'test'},
        'target': {'system': 'orgo', 'organization': org},
        'subject': {'type': 'task', 'id': task},
        'correlation_id': 'e2e.kor.orgo',
        'idempotency_key': 'kor:checkpoint:1',
        'authority': {'kind': 'kor-user-action', 'context': {'subject_ref': 'alice'}},
        'data': {
            'schema_version': '1.1.0', 'work_ref': task, 'checkpoint_ref': 'konvergence-e2e',
            'reported_at': '2026-10-03T12:00:00Z', 'report': report,
        },
        'artifact_refs': [],
        'response': {'acceptance_receipt': True, 'final_receipt': True},
    }


def test_orgo_binding_validates_and_delivers_canonical_receipt(monkeypatch):
    seen = {}
    class Handler(BaseHTTPRequestHandler):
        def do_POST(self):
            size = int(self.headers['Content-Length'])
            body = json.loads(self.rfile.read(size))
            seen['body'] = body
            seen['key'] = self.headers.get('Idempotency-Key')
            receipt = {
                'specversion': 'ik/1.1', 'record_type': 'receipt', 'id': 'receipt-0001',
                'time': '2026-10-03T12:00:01Z', 'interaction_id': body['id'],
                'source': {'system': 'orgo', 'organization': 'org-test'}, 'status': 'succeeded',
                'code': None, 'retryable': False, 'external_reference': 'orgo:task-comment:comment-1',
                'data': {'task_id': body['subject']['id'], 'task_revision': 3, 'comment_id': 'comment-1'},
                'correlation_id': body['correlation_id'],
            }
            payload = json.dumps({'ok': True, 'data': receipt, 'error': None}).encode()
            self.send_response(201); self.send_header('Content-Type', 'application/json'); self.send_header('Content-Length', str(len(payload))); self.end_headers(); self.wfile.write(payload)
        def log_message(self, *_): pass
    server = ThreadingHTTPServer(('127.0.0.1', 0), Handler)
    thread = threading.Thread(target=server.serve_forever, daemon=True); thread.start()
    monkeypatch.setenv('ORGO_BASE_URL', f'http://127.0.0.1:{server.server_port}')
    monkeypatch.setenv('ORGO_KOR_TOKEN', 'test-token')
    monkeypatch.setenv('ORGO_ORGANIZATION_ID', 'org-test')
    monkeypatch.setenv('KOR_ALLOW_INSECURE_LOCAL_ORGO', 'true')
    try:
        binding = load_binding(ROOT / 'deployments/orgo/ik.lock.json')
        principal = Principal('tenant-a', 'alice', frozenset({'interactions:submit'}))
        value = envelope('org-test')
        validated = binding.validate(value, principal)
        assert validated.profile_id == 'orgo.work.status.submit'
        observation = binding.deliver(value, principal)
        assert observation.admission == 'accepted'
        assert observation.outcome == 'succeeded'
        assert observation.owner_revision == 3
        assert seen['key'] == value['idempotency_key']
        assert seen['body'] == value
    finally:
        server.shutdown(); server.server_close()


def test_orgo_binding_fingerprint_ignores_transport_identity(monkeypatch):
    monkeypatch.setenv('ORGO_BASE_URL', 'http://127.0.0.1:9')
    monkeypatch.setenv('ORGO_KOR_TOKEN', 'test-token')
    monkeypatch.setenv('ORGO_ORGANIZATION_ID', 'org-test')
    monkeypatch.setenv('KOR_ALLOW_INSECURE_LOCAL_ORGO', 'true')
    binding = load_binding(ROOT / 'deployments/orgo/ik.lock.json')
    principal = Principal('tenant-a', 'alice', frozenset({'interactions:submit'}))
    a = envelope('org-test')
    b = {**a, 'id': '01J00000000000000000000088', 'time': '2026-10-03T13:00:00Z'}
    assert binding.validate(a, principal).fingerprint == binding.validate(b, principal).fingerprint
