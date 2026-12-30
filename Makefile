PYTHON ?= python
.PHONY: test validate openapi serve worker check release-check
test:
	$(PYTHON) -m pytest -q
validate:
	$(PYTHON) scripts/validate_contracts.py
openapi:
	$(PYTHON) scripts/export_openapi.py
check: test validate
	$(PYTHON) scripts/export_openapi.py --check
	$(PYTHON) -m compileall -q src scripts
	$(PYTHON) scripts/check_links.py
serve:
	$(PYTHON) -m kor_service.cli serve
worker:
	$(PYTHON) -m kor_service.cli worker
release-check:
	$(PYTHON) scripts/release_gate.py
