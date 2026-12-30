import json
from pathlib import Path
import pytest
from kor_service.contracts import Contracts
from kor_service.common import Problem
ROOT=Path(__file__).resolve().parents[1]
@pytest.mark.parametrize('path',sorted((ROOT/'profiles/payloads').glob('*.json')),ids=lambda p:p.stem)
def test_payloads_require_meaning(path):
    c=Contracts(ROOT);fixture=json.loads((ROOT/'tests/fixtures/profiles'/path.name).read_text());c.validate(path.name,fixture['valid'])
    with pytest.raises(Problem):c.validate(path.name,{'schema_version':'1.1.0'})
    for key in fixture['invalid_missing_required']:
        with pytest.raises(Problem):c.validate(path.name,{k:v for k,v in fixture['valid'].items() if k!=key})
def test_queue_separates_state_axes():
    s=json.loads((ROOT/'schemas/pending-interaction.schema.json').read_text());assert not set(s['properties']['transport_state']['enum'])&{'accepted','rejected','succeeded','completed'}
    assert s['properties']['envelope']['$ref']=='https://interaction-kernel.dev/schemas/1.1/envelope.schema.json'
