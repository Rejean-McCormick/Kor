import json,argparse
from pathlib import Path
from jsonschema import Draft202012Validator
from kor_service.contracts import Contracts,FORMATS
ROOT=Path(__file__).resolve().parents[1]
def sample(s):
    if 'const' in s:return s['const']
    if 'enum' in s:return s['enum'][0]
    kind=s.get('type','object');kind=next(k for k in kind if k!='null') if isinstance(kind,list) else kind
    if kind=='object':return {k:sample(s['properties'][k]) for k in s.get('required',[])} or ({'example':'answer'} if s.get('minProperties') else {})
    if kind=='array':return [sample(s['items']) for _ in range(s.get('minItems',0))]
    if kind=='string':return '2030-01-01T00:00:00Z' if s.get('format')=='date-time' else 'example-reference'
    if kind in ['integer','number']:return s.get('minimum',1)
    if kind=='boolean':return True
    raise AssertionError(kind)
def validate(write=False):
    contracts=Contracts(ROOT);directory=ROOT/'tests/fixtures/profiles';directory.mkdir(parents=True,exist_ok=True);count=0
    for path in sorted((ROOT/'profiles/payloads').glob('*.json')):
        schema=json.loads(path.read_text());v=Draft202012Validator(schema,format_checker=FORMATS);value=sample(schema);v.validate(value)
        assert list(v.iter_errors({'schema_version':'1.1.0'})),path.name
        assert list(v.iter_errors({**value,'unexpected_field':True})),path.name
        for key in schema['required']:assert list(v.iter_errors({k:d for k,d in value.items() if k!=key})),key
        fixture={'valid':value,'invalid_missing_required':schema['required']}
        if write:(directory/path.name).write_text(json.dumps(fixture,indent=2)+'\n')
        else:assert json.loads((directory/path.name).read_text())==fixture,'Fixture drift'
        count+=1
    print(f'{len(contracts.schemas)} schemas meta-validated; {count} payloads: positive, empty, unknown-field and required-field checks PASS')
    print('Canonical IK/owner conformance: BLOCKED (canonical sources not supplied)')
if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--write-fixtures',action='store_true');validate(p.parse_args().write_fixtures)
