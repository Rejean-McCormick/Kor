import json
import re
from datetime import datetime
from jsonschema import Draft202012Validator, FormatChecker
from referencing import Registry, Resource
from referencing.exceptions import NoSuchResource
from .common import Problem
FORMATS = FormatChecker()
@FORMATS.checks('date-time')
def date_time(value):
    if not isinstance(value, str): return True
    if not re.fullmatch(r'\d{4}-\d{2}-\d{2}[Tt]\d{2}:\d{2}:\d{2}(?:\.\d+)?(?:[Zz]|[+-]\d{2}:\d{2})', value): return False
    try:
        datetime.fromisoformat(value.upper().replace('Z', '+00:00'))
        return True
    except ValueError: return False

class Contracts:
    def __init__(self, root):
        self.schemas = {}; self.by_file = {}
        for folder in [root/'schemas', root/'profiles/payloads']:
            for path in folder.glob('*.json'):
                value = json.loads(path.read_text())
                Draft202012Validator.check_schema(value)
                self.schemas[value['$id']] = value
                self.by_file[path.name] = value
        def refuse(uri): raise NoSuchResource(ref=uri)
        self.registry = Registry(retrieve=refuse).with_resources((uri, Resource.from_contents(s)) for uri, s in self.schemas.items())
    def validate(self, filename, value):
        try:
            error = next(Draft202012Validator(self.by_file[filename], registry=self.registry, format_checker=FORMATS).iter_errors(value), None)
        except Exception as exc:
            raise Problem(503, 'unresolved_contract', 'Required canonical dependency is not installed') from exc
        if error:
            path = '/'.join(map(str, error.absolute_path))
            raise Problem(422, 'schema_invalid', f'Invalid {filename} at /{path}: {error.validator}')
