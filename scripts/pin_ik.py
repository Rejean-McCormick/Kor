"""Pin supplied canonical inputs; hashing is not a claim of provenance/conformance."""
import argparse,hashlib,json
from pathlib import Path
p=argparse.ArgumentParser();p.add_argument('directory',type=Path)
for name in ['adapter','baseline','envelope-schema','profile-schema','receipt-schema']:p.add_argument('--'+name,required=True)
p.add_argument('--owner-profile',action='append',required=True);a=p.parse_args();root=a.directory.resolve();files={}
for path in sorted(root.rglob('*')):
    if path.is_file() and path.name!='ik.lock.json' and '__pycache__' not in path.parts:
        if not path.resolve().is_relative_to(root):raise SystemExit('External symlink refused')
        files[str(path.relative_to(root))]=hashlib.sha256(path.read_bytes()).hexdigest()
for name in [a.adapter,a.envelope_schema,a.profile_schema,a.receipt_schema]:
    if name not in files:raise SystemExit('Missing canonical input: '+name)
lock={'specversion':'ik/1.1','baseline':a.baseline,'adapter':a.adapter,'owner_profiles':a.owner_profile,'canonical_schemas':{'envelope':a.envelope_schema,'profile':a.profile_schema,'receipt':a.receipt_schema},'files':files}
(root/'ik.lock.json').write_text(json.dumps(lock,indent=2)+'\n');print('Files pinned; upstream conformance remains required')
