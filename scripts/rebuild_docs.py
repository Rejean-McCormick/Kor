from pathlib import Path

root = Path(__file__).resolve().parents[1]
files = sorted((root / 'docs').glob('[0-9][0-9]_*.md'))
assert len(files) == 62, f'expected 62 numbered documentation chapters, found {len(files)}'
header = (
    '# Kor complete documentation — 0.7 runtime\n\n'
    'See IMPLEMENTATION.fr.md and VALIDATION.md for actual implementation evidence. '
    'The adaptive-surface/attention/freshness model in chapters 58–61 is implemented by the Kor 0.7 runtime; deployment-specific owner bindings, external providers and release evidence remain separate obligations.\n\n'
)
(root / 'docs/KOR_COMPLETE_DOCUMENTATION.md').write_text(
    header + '\n\n---\n\n'.join(
        '<!-- Source: ' + p.name + ' -->\n\n' + p.read_text() for p in files
    )
)
print('Rebuilt', len(files), 'chapters')
