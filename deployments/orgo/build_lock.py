from __future__ import annotations
import hashlib, json
from pathlib import Path
ROOT = Path(__file__).resolve().parent
files = {}
for path in sorted(ROOT.rglob('*')):
    if path.is_file() and path.name not in {'ik.lock.json', 'build_lock.py'} and '__pycache__' not in path.parts:
        files[str(path.relative_to(ROOT))] = hashlib.sha256(path.read_bytes()).hexdigest()
lock = {
    'specversion': 'ik/1.1',
    'baseline': 'interaction-kernel snapshot supplied with Kor/Orgo qualification 2026-10-03',
    'adapter': 'orgo_binding.py',
    'owner_profiles': ['orgo.work.status.submit/1.1.0'],
    'canonical_schemas': {
        'envelope': 'canonical/envelope.schema.json',
        'profile': 'canonical/profile.schema.json',
        'receipt': 'canonical/receipt.schema.json',
    },
    'profile_contracts': {
        'orgo.work.status.submit/1.1.0': {
            'descriptor': 'profiles/orgo.work.status.submit-1.1.0.profile.json',
            'payload': 'profiles/work-status-submit-1.1.0.schema.json',
        }
    },
    'files': files,
}
(ROOT / 'ik.lock.json').write_text(json.dumps(lock, indent=2) + '\n', encoding='utf-8')
print('Wrote', ROOT / 'ik.lock.json')
