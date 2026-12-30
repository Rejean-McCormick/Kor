import argparse,json,tempfile
from pathlib import Path
from kor_service.cli import init_local
from kor_service.app import create_app
from kor_service.config import Settings
ROOT=Path(__file__).resolve().parents[1]
def generate():
    with tempfile.TemporaryDirectory() as directory:
        p=Path(directory);init_local(p,quiet=True)
        return create_app(Settings(database=p/'db',auth_file=p/'auth.json',encryption_key_file=p/'data.key')).openapi()
if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--check',action='store_true');args=parser.parse_args()
    output=json.dumps(generate(),indent=2,sort_keys=True,ensure_ascii=False)+'\n';path=ROOT/'openapi/kor-service.openapi.json'
    if args.check:assert path.read_text()==output,'OpenAPI drift';print('OpenAPI snapshot matches source')
    else:path.write_text(output);print('OpenAPI exported')
