from pathlib import Path
import re
root=Path(__file__).resolve().parents[1];missing=[];count=0
for p in root.rglob('*.md'):
    if any(part in {'.gradle','build','.git','__pycache__'} for part in p.parts):continue
    for dest in re.findall(r'\]\(([^)]+)\)',p.read_text()):
        if '://' in dest or dest.startswith(('#','mailto:')):continue
        dest=dest.split('#')[0]
        if dest:
            count+=1
            if not (p.parent/dest).exists():missing.append((str(p.relative_to(root)),dest))
if missing:
    for entry in missing:print(*entry)
    raise SystemExit('Missing local Markdown targets')
print(count,'local Markdown links resolve')
