# Test and Acceptance Plan

## Scope

Acceptance covers the complete system and its cross-boundary invariants. Passing isolated Android/email features is insufficient if canonical IK identity, authority or reconciliation diverges across transports.

## Unit tests

- Korio projection schema/rendering;
- Profile-aware action mapping;
- IK envelope builder without semantic field drift;
- pending-interaction queue transitions;
- IK request fingerprint/idempotency integration vectors where required;
- email reply grammar and quoted-text rejection;
- relay frame replay/dedupe/backpressure;
- QR presentation/proof checks;
- offline assurance state language;
- qualification policy and EkoH contextual handling;
- semantic package parsing/salience explainability;
- 0.7 attention-class ordering and dismissal/snooze policy;
- revision/freshness state derivation;
- adaptive block fallback selection and capability policy;
- redaction/logging helpers.

## Contract tests

- Konnaxion/Orgo surface-projection contract: stable owner refs, World context, navigation, permissions, summaries, stats, `kor.surface/1.1` attention/promotion/continuation and available actions;
- when `kor.surface/1.2` lands: backward compatibility plus revision/freshness, interruption/dismissal policy, semantic blocks, capability requirements and safe fallbacks;
- Android ↔ Kor Service OpenAPI;
- Kor ↔ pinned IK envelope/Profile schemas;
- each Kor-supported Profile payload descriptor;
- Kor/Orgo Profile adapter;
- Da'at/Kristal artifact boundary when exercised;
- EkoH/SemantiK adapters;
- provider callback signatures;
- legacy 0.3 migration fixtures.

## Integration tests

- durable service persistence/outbox where applicable;
- at-least-once send with idempotent processing;
- same key + same fingerprint replay;
- same key + different fingerprint conflict;
- Task Offer concurrent accept race resolved by Orgo;
- device revocation;
- tenant/reader isolation;
- email/relay duplicate delivery converging on one canonical interaction;
- artifact upload interrupted/reconciled;
- owner event drives projection refresh.

## Android instrumentation

Across API 26 and representative current levels, including target API family:

- World selection and tenant/account isolation;
- projected navigation preserves owner destination/object references;
- 3–5 primary phone destinations plus full authorized navigation through More/equivalent;
- attention/urgency changes do not reorder primary navigation; explicit promotion changes landing/content order only;
- ranking reasons are visible/explainable and required/deadline signals outrank recency/frequency;
- 0.7 runtime: lexicographic attention class cannot be overridden by optional owner weight/local engagement;
- 0.7 runtime: required/critical attention cannot be locally dismissed when policy forbids it; snooze/dismiss/acknowledge remain distinct;
- 0.7 runtime: cross-World attention exposes only policy-authorized minimal context and switches World before detail/action;
- local seen state suppresses repeated unread/changed promotion only after the current projection was viewed;
- 0.7 runtime: seen/change state binds to owner revision and reappears when revision advances;
- search and pinning in More never hide an authorized destination;
- `parent_surface_ref` reconstructs Back hierarchy and last-opened context restores after process restart;
- `kor://surface/<id>` opens only an already-authorized cached surface and performs no business action;
- offline `owner_action_ref` queues locally, then transport/admission/outcome remain distinct through reconciliation;
- main page renders short state, one dominant action, bounded stats and relevant items without desktop-dashboard overflow;
- 0.7 runtime: adaptive detail blocks render accessible equivalents without changing owner facts/actions;
- 0.7 runtime: capability-required/preferred/optional paths behave correctly for granted, denied and unavailable device capabilities;
- 0.7 runtime: stale/expired operational data is visibly distinguished and sensitive actions revalidate context/revision;
- deep links/notifications resolve to owner context rather than forcing a generic inbox detour when possible;
- install/enrollment/logout;
- notification allow/deny;
- camera allow/deny;
- QR from paper/screen;
- online and offline QR verification states;
- process death/reboot with pending interactions;
- WorkManager retry/reconciliation;
- location session start/stop and precision choices;
- Local Only Hotspot host/join on physical devices;
- NSD/manual fallback;
- fake relay fingerprint mismatch;
- relay operation without Internet;
- TalkBack/large font/keyboard or switch paths;
- account/organization isolation;
- semantic constellation + structured equivalent.

## Security tests

- altered signed projection/package fails integrity verification;
- altered canonical IK payload fails expected validation/signature/trust policy;
- unknown Profile/security-critical version fails closed;
- stale revocation state renders `VALID_OFFLINE_UNCONFIRMED`;
- copied single-use QR cannot double-redeem online;
- holder binding rejects wrong subject/device where required;
- token not embedded in pending interaction/local transport payload;
- malicious HTML/MIME safely handled;
- push/email/relay transport cannot create authority;
- protected Task cannot be inferred through identifiers/counts/notifications;
- relay host cannot mint valid owner-domain authority.

## Core offline acceptance

1. synchronize an authorized Task/Korio projection, trust material and instructions;
2. enter airplane mode;
3. read/explore context and capture evidence;
4. make an allowed human action;
5. Kor builds a complete IK envelope and stores `PendingInteraction`;
6. UI says queued/local, not accepted or completed;
7. owner state changes remotely to create a meaningful conflict;
8. reconnect/relay forward;
9. interaction is admitted/rejected exactly once logically;
10. artifact upload is idempotent;
11. projection reconciles to owner result with clear explanation.

## Cross-transport identity acceptance

For one owner-published interaction:

1. render Android Korio;
2. render email Korio;
3. render Markdown/plain fallback;
4. open semantic constellation context;
5. verify all reference the same IK `id`/Profile;
6. verify each has its own scoped projection/transport ID;
7. accept through Android and separately replay the same logical response through a duplicated transport fixture;
8. verify one owner logical effect;
9. verify `accepted` and terminal outcome remain distinct in UI/logs.

## Task Offer end-to-end

1. Orgo commits offer context;
2. emits `orgo.task.offer.published` Event;
3. Kor renders accept-by/execute-by facts;
4. candidate accepts;
5. Kor emits `orgo.task.offer.respond` Command with causal/idempotent semantics;
6. Orgo resolves race and commits assignment or rejection;
7. Receipt/Event returns;
8. Kor projection reflects authoritative result;
9. no shadow `DispatchOffer.ACCEPTED` is treated as canonical.

## Mandate end-to-end

1. user receives scoped authority material/presentation;
2. QR shown on device or paper;
3. verifier validates proof/scope/holder/freshness;
4. UI states exact assurance level;
5. if exercise changes state, verifier/Kor emits the required IK command;
6. owner redeem occurs exactly once;
7. execution evidence/projection updates without exposing unrelated context.

## Email acceptance

- exact raw source digest preservation;
- Message-ID/References threading is transport-only;
- `X-Kor-Interaction-ID` maps to canonical IK ID;
- machine part stripping leaves complete safe Markdown;
- untrusted Authentication-Results cannot authorize domain actions;
- DSN/MDN do not become business completion;
- GET App Link cannot accept/redeem;
- quoted historical `ACCEPT` not parsed as new intent;
- deterministic reply maps to correct new Profile interaction/causation;
- Open in Kor resolves the same canonical IK interaction.

## Scenario-adaptation acceptance — 0.7 runtime

The adaptive runtime is not accepted merely because every block type has a screenshot. It must pass scenario archetypes covering the eight experience bands in [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md). At minimum:

1. investigation/evidence comparison with changed source revision;
2. learning/knowledge capture with media + photo/audio draft;
3. collaborative creation with draft/version continuity;
4. collective choice with criteria/evidence/disagreement visible;
5. field execution with checklist + offline evidence;
6. critical coordination with cross-World interruption + freshness + degraded network;
7. after-action review with timeline and historical revision integrity;
8. public/multilingual publication superseded after source change.

Each case must verify owner references/permissions, accessible rendering, honest offline state, freshness, action boundary and recovery from unavailable device capabilities.

## Performance targets

Targets are measured on declared baseline devices/environments, not assumed facts:

- cached projection interactive p95 < 500 ms after navigation;
- local QR decode + cryptographic checks p95 < 300 ms for supported payload size;
- cold start to useful cached surface p95 < 3 s;
- queueing complete pending IK interaction < 100 ms perceived operation;
- no main-thread network/crypto causing ANR.

## Release acceptance

All applicable release requirements in [`49_RELEASE_REQUIREMENTS.md`](49_RELEASE_REQUIREMENTS.md) must pass, including IK/Profile conformance, cross-transport tests, offline/relay tests, accessibility/localization, privacy/security and rollback/migration validation.
