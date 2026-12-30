# Contributing

Read `AGENTS.md`, `IMPLEMENTATION.fr.md` and `evidence/release-status.json`. Preserve full product scope and separate requirements from implementation evidence.

Create a Python 3.14 environment, run `python -m pip install -e ".[test]"`, then run `make check`.

After API changes, run `make openapi` and review the diff. After numbered chapter edits, run `python scripts/rebuild_docs.py`. Version breaking contracts and retain negative fixtures. Never treat the test owner as a canonical IK implementation. Owner Profiles must be explicitly registered and pinned.

Android compile/JVM/lint checks run from `android/` with the committed wrapper. Physical-device journeys are separate gates. Never mark a gate passed without evidence. Never commit tokens, keys, source evidence or local databases.
