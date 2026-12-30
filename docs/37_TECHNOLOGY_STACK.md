# Technology Stack

**Baseline:** 2026-09-30. Versions are pinned in implementation catalogs/lockfiles, not in prose unless compatibility requires it.

## Android application

### Language: Kotlin

Use Kotlin as the only first-party Android implementation language except generated Java-compatible bindings. Coroutines and `Flow` provide structured concurrency and reactive state.

### UI: Jetpack Compose + Material primitives + owner-surface projection + contextual semantic constellation

Reasons:

- modern Android-native UI;
- accessibility semantics and dynamic layout support;
- clear state-driven rendering for offline/sync states;
- easy adaptive layouts for phones/tablets.

The Kor visual system layers product tokens on Material primitives. Normal owner-surface projections use conventional Compose navigation/lists/cards/detail layouts optimized for sparse phone pages. When a semantic constellation is opened contextually, it uses a custom Compose `Layout` for accessible concept elements and Canvas/draw layers for relations/motion; it is not an opaque WebView.

### Architecture: feature modules + unidirectional data flow

Recommended modules:

```text
:app
:core:model
:core:contracts
:core:crypto
:core:network
:core:database
:core:sync
:core:design
:feature:inbox
:feature:korio
:feature:project
:feature:tasks
:feature:roles
:feature:credentials
:feature:mandates
:feature:scanner
:feature:evidence
:feature:nearby
:feature:availability
:feature:settings
```

UI reads immutable state from ViewModels/use cases and emits intents. Persistence/network code never directly controls UI widgets.

### Local database: Room

Use Room for:

- Korio headers/projections and representation metadata;
- bounded semantic packages/concept neighborhoods;
- EmailArtifact metadata/source references (raw bytes may live in protected file/object storage);
- thread/context projections;
- task bundles;
- delivery/reconciliation state;
- pending IK interaction queue;
- evidence drafts;
- relay cache index;
- trust bundle metadata.

Sensitive fields are encrypted at application level when needed. Android file-based encryption provides device-at-rest baseline; Android Keystore protects wrapping keys.

### Preferences: DataStore

Use DataStore for non-secret application preferences and feature flags cached locally. Never store bearer tokens or private signing keys in plain preferences.

### Key storage: Android Keystore

Use Keystore-backed keys for device signing/key agreement where supported. Private device keys are non-exportable where hardware/device capabilities permit. Server/issuer signing keys belong in server KMS/HSM infrastructure, never in the APK.

### Background/retry: WorkManager

Use WorkManager for persistent synchronization, deferred uploads, receipt flush, trust-bundle refresh and cleanup. Android recommends WorkManager for work that must survive app exit/restart. Coroutines handle foreground/in-process tasks.

### Push: Firebase Cloud Messaging

FCM is an online wake-up/delivery hint. Push bodies should contain minimal sensitive data. On receipt, Kor synchronizes Korio projections, relevant IK records and authoritative owner-domain projections. FCM delivery is not proof of user acceptance or canonical commit.

### QR/barcode: CameraX + bundled ML Kit Barcode Scanning

Use custom CameraX UI with the **bundled** ML Kit barcode model so mandate scanning works immediately offline after installation. Restrict detector formats to QR (and optionally Aztec later) for speed and reduced ambiguity.

Google’s ML Kit documentation states barcode scanning runs on-device/offline; the bundled model avoids a first-use model download.

### Local connectivity: Local Only Hotspot + NSD

Kor Relay baseline:

- `WifiManager.startLocalOnlyHotspot()`;
- `NEARBY_WIFI_DEVICES` on Android 13+;
- NSD/DNS-SD service advertisement/discovery;
- TCP/TLS local application protocol.

Alternative local-transport adapters may be added only behind the same `LocalTransport` contract and must preserve the relay authority/identity invariants.

### Location

Use platform/Fused location through an abstraction. Location sharing is user-started, task-scoped and visible. A foreground service of type `location` is used only while a session is actively sharing and only after foreground user action/permissions.

### Authentication

Protocol: OAuth 2.0 / OpenID Connect Authorization Code with PKCE in system browser/custom tab. Prefer passkeys or strong identity-provider methods where tenant infrastructure supports them. Access tokens are short-lived; refresh/session material is stored using platform-secure facilities and tenant policy.

Do not implement password collection directly in Kor unless there is a separately approved identity architecture.

## Interaction Kernel bindings

Kor MUST generate or consume bindings from the pinned canonical IK schemas/Profile descriptors. The app/service contract layer keeps IK types distinct from Korio projection types. No Kor-owned schema may become a forked envelope definition.

Recommended package boundary:

```text
packages/ik-bindings     generated/pinned external canonical types
packages/korio           Kor projection/rendering types
services/kor/adapters/ik boundary validation/admission/emission
```

## Wire formats

### Cloud APIs

- HTTPS;
- JSON for general APIs;
- OpenAPI 3.1 contract;
- ETag/revision fields for optimistic concurrency;
- IK `idempotency_key`/request fingerprint semantics for retryable logical effects.

### Compact/signed objects

- deterministic/canonical CBOR;
- COSE-style protected signature envelope;
- ES256 (ECDSA P-256 + SHA-256) baseline profile;
- explicit `kid`, issuer and algorithm allowlist;
- Base64url only when embedding binary in text; QR can encode compact bytes through an agreed textual/binary profile.

### Local Kor Relay

- TCP/TLS 1.3-oriented secure channel;
- length-delimited CBOR frames;
- bounded frame size;
- content digests;
- resumable chunk transfer for attachments.

Do not invent canonical interaction serialization per feature; cross-system semantics map to the pinned IK contracts/Profiles, while Kor transports carry Korio projections and authorized artifacts.

## Ariane-aligned service stack

The supplied Ariane reference implementation is the default alignment point for Kor service-side infrastructure. Unless a concrete integration requirement justifies divergence, use:

- Python 3.14 release/CI target with compatibility declared in lockfiles;
- FastAPI HTTP service;
- Pydantic v2 + pydantic-settings contracts/config;
- Uvicorn ASGI runtime;
- httpx for HTTP adapters;
- JSON Schema/OpenAPI contract validation;
- pytest;
- `uv`-compatible dependency workflow;
- ports/adapters / anti-corruption layers;
- content-addressed immutable artifacts where appropriate;
- explicit registry/version/pin concepts for semantic, trust and policy packs;
- fail-closed authority/security checks.

A web operator/control-plane surface, if needed, should align with Ariane's TypeScript + React + Vite + pnpm + Vitest + Playwright + OpenAPI type generation stack rather than introduce an unrelated framework.

### Service persistence requirements

Physical infrastructure remains deployment-specific, but service adapters require durable/idempotent storage semantics for projection delivery, pending interaction emission, source artifacts, transport receipts, devices and reconciliation. Large email/evidence artifacts belong in object/source storage with digests; transactional metadata belongs in a durable relational/transactional store. Queue/outbox processing and KMS/HSM integration remain recommended deployment capabilities.

See [`55_ARIANE_ALIGNMENT.md`](55_ARIANE_ALIGNMENT.md).

## Semantic processing

Heavy SemantiK Architect work remains upstream. Kor receives versioned semantic packages plus human projections. Android adds a lightweight local navigation runtime capable of bounded focus/neighborhood traversal, deterministic ranking/clustering and action/projection lookup. This is sufficient for a native semantic constellation without performing full NLP/LLM processing on-device.

Low-bandwidth human delivery uses `text/markdown; charset=UTF-8; variant=CommonMark`. The same semantic source can generate Markdown, plain text, HTML and app constellation projections.

## Dependency policy

- Prefer AndroidX/Jetpack and well-maintained standards-based libraries.
- Every third-party dependency must have license review, security update path and removal strategy.
- No advertising SDK.
- No SDK whose primary business model requires cross-app behavioral tracking.
- Analytics must be self-hostable or contractually/privacy reviewed and disabled for sensitive content by default.
- Use a Gradle version catalog and dependency verification.

## Build and quality

- Gradle Kotlin DSL;
- Android App Bundle release;
- R8/minification for release after compatibility tests;
- reproducible CI inputs where practical;
- unit, instrumentation and contract tests;
- static analysis (`lint`, Kotlin compiler checks, formatting/lint tool selected by team);
- dependency/SBOM generation;
- signed release through controlled Play Console pipeline.
