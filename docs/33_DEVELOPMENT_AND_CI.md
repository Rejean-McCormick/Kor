# Development, Build and CI

The Python service and Android app are present. See the [implementation notes](../IMPLEMENTATION.fr.md), [local validation](../VALIDATION.md) and [release requirements](49_RELEASE_REQUIREMENTS.md) for the evidence and remaining release gates.

## Toolchain target

Android:

- current stable Android Studio compatible with `compileSdk 36+`;
- JDK version pinned by Gradle toolchain;
- Kotlin and Android Gradle Plugin versions pinned in the repository;
- Gradle Wrapper committed;
- physical-device testing for camera, QR, notifications, foreground location and offline transitions.

Kor Service:

- runtime and package-manager versions MUST be pinned;
- dependency lockfiles MUST be committed;
- database migrations MUST be forward-reviewed and rollback-aware;
- generated OpenAPI/contracts MUST be reproducible.

## Local developer path

For the Koali Windows profile, follow the [integrated startup and health checks](../README.md#run). For the standalone service, create a Python 3.14 environment in the Kor repository. Initialize the local credentials once.

```powershell
py -3.14 -m venv .venv
.\.venv\Scripts\python.exe -m pip install -e ".[test]"
.\.venv\Scripts\python.exe -m kor_service.cli init-local
$korLocalDirectory = (Resolve-Path ./var/local).Path
$env:KOR_AUTH_FILE = Join-Path $korLocalDirectory 'auth.json'
$env:KOR_ENCRYPTION_KEY_FILE = Join-Path $korLocalDirectory 'data.key'
$env:KOR_DATABASE = Join-Path $korLocalDirectory 'kor.sqlite3'
.\.venv\Scripts\python.exe -m kor_service.cli serve
```

The standalone service defaults to port `8080`. Keep the generated credential files local. For service checks, use `make check` where Make is available or run the individual commands from the [Makefile](../Makefile) with the virtual environment's Python. From `android/`, use the Gradle wrapper with an installed Android SDK:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Record service, Android build and device results independently. For the Kor–Orgo owner transaction, use Orgo’s `validation/kor-orgo-konvergence/README.md` and its isolated test prerequisites.

## Required CI gates

Every merge to the protected default branch SHOULD require:

1. formatting/static analysis;
2. Android unit tests and lint;
3. Kor Service/IK adapter unit/integration tests;
4. JSON Schema and OpenAPI validation;
5. Korio projection signing/rendering vectors plus pinned IK conformance vectors;
6. local relay protocol fuzz/size/replay tests;
7. contract compatibility checks against supported Orgo versions;
8. database migration checks;
9. dependency and secret scanning;
10. SBOM generation for release builds;
11. release signing only from protected CI/release infrastructure;
12. instrumentation tests for critical flows on at least one supported API level.

## Critical instrumentation journeys

The release pipeline MUST exercise, where technically automatable:

- sign-in and device registration;
- notification permission allowed and denied;
- offer receipt, accept, decline and expiry;
- race where another candidate accepts first;
- offline accept queued then reconciled;
- QR present and scan from another phone;
- QR scan from printed paper;
- expired, revoked, wrong-scope and replayed QR;
- online redeem and offline verification states;
- start/stop location-sharing foreground service;
- start/join Local Only Hotspot and NSD discovery;
- Kor Relay join-fingerprint mismatch rejection;
- local contribution relay and later reconciliation;
- connectivity loss/recovery during a mission;
- `.eml` import and attachment constraints;
- loss/revocation of a device session;
- app process death during queued synchronization.

## Contract generation

OpenAPI and JSON Schema in `openapi/` and `schemas/` are source contracts. Generated Kotlin/server models MUST NOT be hand-edited. CI SHOULD regenerate and fail on unexpected diffs.

## Dependency policy

Dependencies MUST have a clear product purpose. Avoid SDKs that collect data unrelated to core functionality. Any SDK affecting Google Play Data Safety, location, identifiers, advertising, analytics or diagnostics MUST undergo privacy/security review before addition.

## Release provenance

A production build SHOULD record:

- git commit SHA;
- version name/code;
- build timestamp;
- dependency lock/SBOM identifier;
- signing identity reference;
- migration version;
- Kor Service/API and IK/Profile compatibility range.

## Branch and review policy

Changes affecting mandate cryptography, identity, authorization, EkoH gating, sensitive transport policy, foreground location, deletion/retention, or Play permissions require security/privacy review in addition to ordinary code review.

## Ariane-aligned service gates

For the Kor Python service, mirror the supplied Ariane release-gate shape where applicable:

- Python 3.14 CI target;
- dependency sync/lock with `uv`-compatible workflow;
- `compileall`/static import sanity;
- pytest;
- OpenAPI/schema lock validation;
- frontend TypeScript typecheck/Vitest/Playwright only if a Kor operator web surface is created;
- end-to-end startup readiness checks;
- artifacts/logs retained on CI failure.

Android maintains its own Gradle/lint/unit/instrumented/Compose accessibility gates.
