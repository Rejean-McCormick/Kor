# Release Requirements

A public Kor release is not shippable until all applicable items are satisfied.

## Product

- Kor/Korio terminology consistent across UI, docs and schemas.
- Kor phone navigation demonstrably derives from authorized Konnaxion/Orgo navigation/owner references; no fixed Kor-only taxonomy is treated as canonical.
- World switching and projected surface filtering preserve tenant/membership/permission boundaries.
- Main landing surfaces follow the minimal mobile grammar: context, short state, one dominant action, bounded stats and relevant items.
- Primary navigation remains stable under attention/urgency/recency changes; dynamic ranking affects landing/content promotion, not tab identity/order.
- Promoted content has an explainable owner/local reason; temporary dismissal never makes an authorized destination undiscoverable.
- When the 0.7 adaptive model ships, attention precedence is class-based: optional owner/local weighting cannot outrank safety/required/due classes.
- Required/critical attention obeys owner dismissal/snooze policy; local “hide” cannot suppress a forbidden-to-dismiss current revision.
- Seen/dismiss/snooze state is revision-bound; newer owner revisions can re-enter attention.
- Cross-World critical attention is owner-policy-gated, privacy-minimal and switches World before detail/action.
- Adaptive detail blocks have safe unsupported-client fallbacks; critical meaning is not silently discarded.
- Freshness/staleness is visible for operational content and sensitive actions respect stale/expired policy.
- Device capability requirements have required/preferred/optional behavior and permission-safe fallbacks.
- Search/Back/deep-link restoration preserve owner hierarchy and never grant access from a locator alone.
- Offline owner-action queue is tested so button press, transport, admission and owner outcome remain distinct.
- Korio, semantic constellation, relay and QR remain contextual capabilities rather than mandatory top-level product domains.
- No advertising SDK or ad surface.
- Onboarding explains Internet/offline/local-network behavior.
- Task Offer separates acceptance deadline from execution deadline.
- Offline/provisional states are visibly distinct from authoritative commits.
- Credential UI avoids universal trust scores.
- Korio is implemented as a human-facing projection bound to an IK interaction/reference, not a parallel canonical message envelope.
- Canonical interaction identity uses IK `id`; projection and transport IDs remain explicitly non-canonical.
- The release claims the complete applicable Kor contract; capability flags do not redefine a smaller MVP/product architecture.

## Android / Play

- target API meets current Google Play requirement (API 36+ for the 2026-09-30 baseline).
- release as Android App Bundle.
- Data Safety form matches actual SDK/runtime behavior.
- privacy policy published and linked.
- all foreground service types declared in manifest and Play Console when required.
- foreground-service demonstration videos prepared for Play declarations where required.
- notification permission requested contextually.
- Local Only Hotspot permission behavior tested on supported OS range.
- no restricted permissions without approved necessity/policy basis.
- store listing accurately says “free/ad-free” only if commercial policy guarantees that user experience.


## IK/Profile conformance

- supported `ik/1.1` envelope behavior passes the pinned IK conformance/TCK baseline;
- every Kor-produced cross-system interaction validates against the canonical IK envelope and its pinned Profile/payload schema;
- Profile authority/idempotency/response requirements are enforced without Kor-local weakening;
- same `idempotency_key` + same semantic fingerprint replays without a new effect; conflicting fingerprint is rejected/flagged per IK semantics;
- transport delivery, IK acceptance/final receipt and owner-domain outcome remain distinct in API, UI, telemetry and tests;
- relay/email/Android paths preserve the same canonical IK `id` when they are projections/deliveries of the same interaction;
- legacy 0.3 Korio/Local Command/DispatchOffer/MandateCredential contracts cannot enter the current path except through explicit migration adapters;
- owner Profiles take precedence over duplicate Kor-local semantics.

## Security

- independent threat-model review complete;
- issuer/service keys in KMS/HSM;
- no production secrets in app/repo;
- certificate/public-key rotation tested;
- offline QR validation state wording tested;
- local relay impersonation/replay/flood tests pass;
- cross-tenant authorization tests pass;
- SBOM and dependency vulnerability scan generated.

## Reliability

- sync survives process death and reboot;
- duplicate replay is idempotent;
- push loss still recovers through pull sync;
- local relay reconnect resumes safely;
- clock skew tests pass;
- database migration tests pass;
- low storage / low battery / Doze cases tested.

## Accessibility/localization

- TalkBack end-to-end task acceptance and QR scan flows;
- large text/reflow tests;
- no color-only statuses;
- English/French resource completeness if both ship; no hard-coded production app-chrome strings;
- dates/times/time zones localized and unambiguous.
- adaptive block accessibility equivalents pass: map/list, relationship/list, media transcript/captions, comparison reflow, capture controls.

## Operations

- dashboards/alerts defined;
- notification provider failure runbook;
- signing-key compromise runbook;
- relay protocol abuse metrics;
- privacy deletion/export process;
- release rollback strategy.

## Email/semantic release gates

Before release with email support:

- Minimal Markdown fixtures render intelligibly in raw/plain form;
- MIME parser fuzz/bounds tests pass;
- deep-link GET is side-effect free;
- DSN/MDN receipt semantics are tested;
- trusted Authentication-Results boundary is configured/tested;
- provider-specific rich markup can be disabled without breaking Korio readability;
- constellation accessibility/list equivalence passes automated/manual checks;
- cached semantic package offline tests pass;
- Kor Service API/schema locks, IK/Profile conformance locks and Ariane-aligned engineering gates pass.
