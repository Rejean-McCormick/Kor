import hashlib,zipfile
from pathlib import Path
root=Path(__file__).resolve().parents[1];ignored={'.git','.gradle','.venv','build','__pycache__','.pytest_cache','var','pytest-of-root','.kotlin'}
def include(p):
    return not any(part in ignored or part.endswith('.egg-info') for part in p.relative_to(root).parts) and p.name not in {'local.properties','CHECKSUMS.sha256','.env'} and not p.name.endswith(('.pyc','.sqlite3','.sqlite3-wal','.sqlite3-shm','.db','.db-wal','.db-shm'))
files=sorted(p for p in root.rglob('*') if p.is_file() and include(p))
(root/'CHECKSUMS.sha256').write_text(''.join(hashlib.sha256(p.read_bytes()).hexdigest()+'  '+str(p.relative_to(root))+'\n' for p in files))
output=root.parent/'kor-0.7.0-source.zip'
with zipfile.ZipFile(output,'w',zipfile.ZIP_DEFLATED,compresslevel=9) as z:
    for p in files+[root/'CHECKSUMS.sha256']:z.write(p,'kor/'+str(p.relative_to(root)))
print(output);print(len(files)+1,'files;',output.stat().st_size,'bytes')
