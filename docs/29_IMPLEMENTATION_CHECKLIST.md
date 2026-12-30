# Implementation Checklist

This checklist covers the **complete Kor system**. Items may be developed in dependency order or in parallel, but none is designated as a reduced MVP scope.

## Repository / contract baseline

- [ ] create `apps/android`, `services/kor`, `packages/contracts`, `packages/ik-bindings`, `packages/korio`, `profiles`
- [ ] pin canonical IK dependency/version and generate bindings
- [ ] validate Kor-supported Profile descriptors against IK Profile schema
- [ ] validate Kor-owned JSON Schemas and OpenAPI
- [ ] CI lint/type/test/build/security gates
- [ ] environment/config schema and secret management

## IK adapter and Korio projection

- [ ] validate inbound/outbound canonical IK envelopes
- [ ] preserve IK `id`, class, Profile, source/target, correlation, causation, idempotency and authority semantics
- [ ] implement `projection_id`-based Korio model
- [ ] Profile-aware projection planner
- [ ] Markdown/plain/HTML/Android/voice renderers
- [ ] interaction-to-projection indexes
- [ ] projection integrity/signing where required
- [ ] explicit IK Receipt vs Kor delivery receipt vs execution evidence model
- [ ] compatibility/golden vectors

## Local pending interactions / sync

- [ ] Room schema for complete IK envelopes plus local queue metadata
- [ ] stable retry identity and IK idempotency/fingerprint behavior
- [ ] pull projection/Event/Receipt synchronization
- [ ] push pending-interaction synchronization
- [ ] accepted ≠ succeeded UI states
- [ ] conflict/rejection explanation UI
- [ ] artifact upload/retry reconciliation
- [ ] retention/cleanup

## Local Kor Relay

- [ ] Local Only Hotspot start/stop UX
- [ ] `NEARBY_WIFI_DEVICES` flow
- [ ] NSD advertisement/discovery
- [ ] join QR + session fingerprint
- [ ] authenticated encrypted local session
- [ ] payload types for IK records/Korio projections/artifacts/trust bundles
- [ ] frame chunking/backpressure/dedupe
- [ ] Kor delivery receipts
- [ ] upstream forwarding without ID rewriting
- [ ] fake-hotspot/replay/flood tests
- [ ] relay host has no implicit business authority

## Authentication / device

- [ ] OIDC Authorization Code + PKCE or approved equivalent
- [ ] explicit subject/organization mapping
- [ ] Android Keystore device key
- [ ] device registration/revocation
- [ ] secure token storage/rotation
- [ ] high-value device-presence/biometric confirmation policy
- [ ] logout/cache behavior

## Availability / qualification / EkoH

- [ ] Kor availability ownership model
- [ ] availability CRUD/versioning
- [ ] `kor.availability.changed` Event emission where configured
- [ ] qualification policy versioning
- [ ] EkoH contextual adapter
- [ ] credential reference verification
- [ ] explainable candidate filtering
- [ ] no universal trust/person score

## Task offers / roles / contributions

- [ ] `orgo.task.offer.published` renderer
- [ ] `orgo.task.offer.respond` builder/admission handling
- [ ] task-offer expiry/race reconciliation
- [ ] role proposal published/respond profiles
- [ ] assignment change projection
- [ ] contribution submission profile
- [ ] acknowledgement/status submission profiles
- [ ] owner-domain state never shadowed as canonical Kor state

## Notifications / calls

- [ ] FCM registration/rotation
- [ ] Android notification channels and permission UX
- [ ] privacy-safe wake-up payloads
- [ ] inline actions map to same IK Profile builders
- [ ] provider delivery receipts remain transport facts
- [ ] voice adapter/opt-in and deterministic response mapping
- [ ] no restricted call-log/SMS permissions

## QR mandate presentation

- [ ] `MandatePresentation` schema/renderer
- [ ] issuer/trust/proof verification
- [ ] compact encoding test vectors
- [ ] CameraX scanning
- [ ] cached trust/revocation bundle with freshness metadata
- [ ] online vs offline assurance language
- [ ] holder binding where required
- [ ] explicit IK command for redeem/exercise owner effect
- [ ] paper layout and accessibility fallback

## Evidence

- [ ] local immutable capture/digests
- [ ] EvidenceDraft model
- [ ] owner artifact upload/reference handling
- [ ] untrusted file/type/size policy
- [ ] `orgo.evidence.submit` / work-status interactions
- [ ] provenance preservation
- [ ] Da'at/Kristal path when epistemic processing is required

## Location

- [ ] explicit location-session UX
- [ ] foreground location service and manifest declarations
- [ ] precision/viewer/retention policy
- [ ] offline sample behavior
- [ ] Profile/Event publication where authorized
- [ ] Play foreground-service declarations/review material

## Email

- [ ] Korio email v2 SMTP/MIME adapter
- [ ] Markdown complete baseline
- [ ] compatible multipart/alternative rendering
- [ ] portable rich package with optional canonical IK record
- [ ] raw EmailArtifact store/digest/bounded parser
- [ ] App Link/share/open integration
- [ ] Message-ID/References transport threading
- [ ] canonical IK causation/correlation mapping
- [ ] DSN/MDN transport observations
- [ ] trusted Authentication-Results boundary
- [ ] deterministic reply → IK interaction mapping
- [ ] duplicate/retry idempotency handling

## Mobile projection / navigation

- [x] Kor-side owner-surface projection contract accepts `kor.surface/1.0` and `kor.surface/1.1`; upstream Konnaxion/Orgo publisher adapters still required
- [x] World/context switch implemented over subject-scoped cached surfaces; upstream authorization remains owner responsibility
- [x] projected destinations retain owner refs and HTTPS deep links
- [x] phone primary navigation derives from cached owner navigation, not fixed Kor-only tabs
- [x] remaining root destinations reachable through `Plus`
- [x] primary page grammar implemented: announcement + dominant action + max 4 stats + bounded items
- [x] projected child surfaces and HTTPS owner deep links provide progressive disclosure when supplied
- [x] internal `kor://surface/<id>` deep links resolve only to authorized cached surfaces; production notification/App Link provider wiring still required
- [x] account/sync utilities live in header menu; no permanent `Me` tab
- [x] mobile shell contains no mandatory relay/scan/constellation top-level domain
- [x] stable primary nav separated from dynamic attention promotion
- [x] deterministic attention ranking with explicit reason and local seen suppression
- [x] encrypted local open/seen/pin/dismiss state and last-context restoration
- [x] hierarchical Back reconstruction from `parent_surface_ref`
- [x] searchable/pinnable `Plus` without hiding authorized destinations
- [x] offline owner-action reference queue + fail-closed server binding endpoint

## Kor 0.7 adaptive surfaces / attention / context

Design and executable implementation are aligned with `docs/58`–`61`. Deployment owner publishers/bindings remain integration dependencies.

- [x] add backward-compatible `kor.surface/1.2` schema and fixtures
- [x] add owner `revision` / `updated_at` / freshness policy and client freshness derivation
- [x] migrate local seen/dismiss/snooze state to revision-bound semantics
- [x] replace flat additive promotion precedence with lexicographic attention classes + deterministic within-class tie-breaks
- [x] enforce owner dismissal/snooze/acknowledgement policy; required/critical cannot be hidden locally when forbidden
- [x] implement bounded home attention slots and owner grouping/deduplication
- [x] implement privacy-minimal, policy-gated cross-World critical attention rail
- [x] implement semantic block renderer registry + unsupported-block safe fallback
- [x] implement `checklist` block with local/submitted/owner-confirmed states
- [x] implement `form` block with drafts/validation/submission boundary
- [x] implement `capture` block for photo/file/QR and policy-approved audio/location modes
- [x] implement `evidence` block with provenance/integrity/upload state
- [x] implement `timeline` block with observed/recorded/sync time distinctions where supplied
- [x] implement `map` block + accessible list alternative + freshness labels
- [x] implement `compare` block + accessible reflow and unknown/not-comparable states
- [x] implement contextual `discussion` / `media` / `relationship` / `status` blocks
- [x] implement capability requirement resolver (`required` / `preferred` / `optional`) and owner fallback
- [x] persist generalized adaptive capture drafts across process death/offline
- [x] implement translation/source revision status and stale-translation UX
- [x] move all Android user-facing chrome strings to localized resources
- [x] add scenario-archetype test suite from `61_SCENARIO_ADAPTATION_MATRIX.md`

## Semantic constellation

- [ ] semantic upstream adapter
- [ ] semantic package + content/policy versioning
- [ ] Profile/domain/ArtifactRef relationships
- [ ] lightweight local navigation runtime
- [ ] Compose constellation
- [ ] complete structured/list accessibility equivalent
- [ ] offline neighborhood cache/prefetch
- [ ] stale/permission/version invalidation
- [ ] salience explainability

## Security / privacy

- [ ] threat model reviewed
- [ ] receiver-local authority/admission tests
- [ ] tenant/organization isolation tests
- [ ] no secrets/credentials in locators/logs
- [ ] local backup/encryption policy
- [ ] Data Safety inventory/privacy policy/account deletion
- [ ] high-value action security review
- [ ] penetration testing

## Observability / operations

- [ ] trace IK `id`/correlation without leaking sensitive payloads
- [ ] distinguish transport/admission/domain metrics
- [ ] durable outbox/reconciliation jobs
- [ ] provider dependency health/degraded modes
- [ ] runbooks for push, Orgo, IK/Profile incompatibility, relay, QR keys, location, EkoH and email

## Release / acceptance

- [ ] target/compile SDK policy satisfied
- [ ] `.aab` / Play App Signing
- [ ] privacy/Data Safety/FGS declarations
- [ ] full conformance and scenario suite
- [ ] IK/Profile contract tests
- [ ] email interoperability tests
- [ ] offline/relay end-to-end tests
- [ ] accessibility/localization tests
- [ ] release compatibility manifest includes IK/Profile/Korio/relay versions
- [ ] rollback and migration plan
