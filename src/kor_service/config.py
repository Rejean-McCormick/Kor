import os
from dataclasses import dataclass
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
@dataclass(frozen=True)
class Settings:
    database: Path = Path('var/kor.sqlite3')
    contracts: Path = ROOT
    auth_file: Path | None = None
    encryption_key_file: Path | None = None
    ik_lock: Path | None = None
    fcm_service_account_file: Path | None = None
    max_body_bytes: int = 2_097_152
    max_artifact_body_bytes: int = 16_777_216
    storage_quota: int = 200_000_000
    @classmethod
    def from_env(cls):
        def p(name): return Path(os.environ[name]) if os.environ.get(name) else None
        return cls(database=Path(os.getenv('KOR_DATABASE', 'var/kor.sqlite3')), contracts=Path(os.getenv('KOR_CONTRACTS', str(ROOT))), auth_file=p('KOR_AUTH_FILE'), encryption_key_file=p('KOR_ENCRYPTION_KEY_FILE'), ik_lock=p('KOR_IK_LOCK'), fcm_service_account_file=p('KOR_FCM_SERVICE_ACCOUNT_FILE'), max_body_bytes=int(os.getenv('KOR_MAX_BODY_BYTES','2097152')), max_artifact_body_bytes=int(os.getenv('KOR_MAX_ARTIFACT_BODY_BYTES','16777216')), storage_quota=int(os.getenv('KOR_STORAGE_QUOTA','200000000')))
