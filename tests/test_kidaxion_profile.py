import json
from pathlib import Path
import pytest
from kor_service.kidaxion_profile import project_kidaxion

FIXTURE=json.loads((Path(__file__).parent/'fixtures/mobile-surface-1.2.json').read_text(encoding='utf8'))

def test_reuses_owner_navigation_without_actions():
    result=project_kidaxion(FIXTURE,expected_subject_ref='alice',owner_authorized=True)
    assert result['world_ref']=='world-demo'
    assert result['owner_action_refs']==[]
    assert result['dispatch_allowed'] is False
    assert 'subject_ref' not in result
    assert 'blocks' not in result

def test_rejects_mismatched_audience_and_untrusted_source():
    with pytest.raises(ValueError):project_kidaxion(FIXTURE,expected_subject_ref='bob',owner_authorized=True)
    with pytest.raises(ValueError):project_kidaxion(FIXTURE,expected_subject_ref='alice',owner_authorized=False)
