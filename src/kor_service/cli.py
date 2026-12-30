import argparse
import hashlib
import json
import os
import secrets
import shlex
import time
from pathlib import Path
from cryptography.fernet import Fernet
SCOPES=['projections:read','projections:write','interactions:submit','interactions:read','availability:read','availability:write','artifacts:read','artifacts:write','email:ingress','relay:write','location:read','location:write','devices:write','mandates:read','mandates:write']
def init_local(directory,quiet=False):
    directory.mkdir(parents=True,exist_ok=True);directory.chmod(0o700)
    paths=[directory/n for n in ['auth.json','data.key','token.txt','env.sh']]
    if any(p.exists() for p in paths): raise SystemExit('Refusing to overwrite existing credentials')
    token=secrets.token_urlsafe(40)
    auth={'mode':'local','tokens':[{'sha256':hashlib.sha256(token.encode()).hexdigest(),'tenant':'local','subject':'alice','scopes':SCOPES}]}
    env={'KOR_AUTH_FILE':str(paths[0].resolve()),'KOR_ENCRYPTION_KEY_FILE':str(paths[1].resolve()),'KOR_DATABASE':str((directory/'kor.sqlite3').resolve())}
    values=[json.dumps(auth,indent=2).encode(),Fernet.generate_key(),token.encode(),('\n'.join('export '+k+'='+shlex.quote(v) for k,v in env.items())+'\n').encode()]
    for p,value in zip(paths,values):
        with os.fdopen(os.open(p,os.O_WRONLY|os.O_CREAT|os.O_EXCL,0o600),'wb') as out: out.write(value)
    if not quiet: print('Local credentials created. Source',paths[3],'and read token.txt locally; never commit them.')
def main():
    parser=argparse.ArgumentParser(prog='kor');sub=parser.add_subparsers(dest='command',required=True)
    init=sub.add_parser('init-local');init.add_argument('--directory',type=Path,default=Path('var/local'))
    serve=sub.add_parser('serve');serve.add_argument('--host',default='127.0.0.1');serve.add_argument('--port',type=int,default=8080)
    worker=sub.add_parser('worker');worker.add_argument('--once',action='store_true')
    args=parser.parse_args()
    if args.command=='init-local': init_local(args.directory);return
    from .app import create_app
    app=create_app()
    if args.command=='serve':
        import uvicorn
        uvicorn.run(app,host=args.host,port=args.port,access_log=False)
    else:
        try:
            while True:
                work=app.state.worker.once()
                if args.once: break
                if not work: time.sleep(1)
        except KeyboardInterrupt: pass
if __name__=='__main__': main()
