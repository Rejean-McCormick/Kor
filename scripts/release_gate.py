import json
from pathlib import Path
status=json.loads((Path(__file__).resolve().parents[1]/'evidence/release-status.json').read_text())
failed=[k for k,v in status['gates'].items() if v!='passed']
if failed:raise SystemExit('RELEASE BLOCKED: '+', '.join(failed))
print('All declared release gates passed')
