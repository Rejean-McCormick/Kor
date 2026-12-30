# Python 3.14 runtime baseline — 2026-10-03

- moved the service runtime contract from Python `>=3.12,<3.13` to `>=3.14,<3.15`;
- updated local setup, CI and container runtime to Python 3.14;
- installation now uses `pyproject.toml` directly (`python -m pip install -e ".[test]"`) because the delivered snapshot does not contain the previously referenced `requirements.lock`;
- declared direct dependencies were checked for Python 3.14 metadata/wheels where applicable; full Kor behavioral qualification must still be run in the target Python 3.14 environment.

# 0.7.0

Adaptive Surface runtime update (2026-10-02): implemented backward-compatible `kor.surface/1.2` end to end. The service now validates revision/freshness/interruption/capability metadata and rejects stale/expired sensitive owner actions. Android now renders the complete 1.2 semantic block family (`announcement`, `action`, `stats`, `list`, `checklist`, `form`, `capture`, `evidence`, `timeline`, `map`, `compare`, `discussion`, `media`, `relationship`, `status`), persists encrypted drafts/captures, uploads artifacts before owner-action submission, and keeps transport/admission/owner outcome separate.

Attention now uses lexicographic A0–A7 classes, bounded landing slots, revision-bound seen/dismiss/snooze state and policy-gated cross-World interruption. Added owner revision/freshness UX, translation freshness, conditional form visibility, camera/audio/file/QR/foreground-location capture, biometric gating, OIDC Authorization Code + PKCE, Android Keystore device identity, optional FCM delivery, WorkManager recovery sync, FR/EN chrome localization and explicit online/degraded/offline presentation. Added ADR-0022.

Deployment-specific Konnaxion/Orgo publishers, canonical IK/owner binding and release evidence remain external integration/release dependencies; Kor does not simulate their authority.

# 0.6.0-dev

Attention & Navigation update (2026-10-02): added backward-compatible `kor.surface/1.1` signals for attention, promotion, continuation, stable navigation metadata and secondary actions. Android now keeps owner-derived primary navigation stable while dynamically promoting required/due/changed/resumable surfaces on the World landing page; stores encrypted local seen/open/pin/dismiss state; restores hierarchical back navigation; searches/pins `More`; accepts navigation-only `kor://surface/<id>` deep links; orders promoted page items; and shows explicit queued/admitted/outcome owner-action states.

Owner-action execution now has a fail-closed service endpoint: the client queues only an owner action reference, while the trusted deployment binding builds and validates the canonical interaction before transport. Kor still never treats transport or admission as owner-domain success. Added ADR-0021.

# 0.5.0-dev

Added executable service, encrypted persistence, scoped authentication, queue/reconciliation, deterministic email, relay/signature codecs, sources, location service, devices, semantic navigation, native Android cache/sync client, tests and CI. Strengthened target payload proposals to 1.1.0; original contracts retained. Canonical owner integration and incomplete release gates remain explicitly blocked.

Documentation update (2026-10-02): redefined Kor's primary UX as a filtered, simplified mobile projection of authorized Konnaxion/Orgo Worlds and surfaces. Removed `Explore / Work / Nearby / Me` as canonical navigation, demoted the semantic constellation to contextual exploration, and added ADR-0020 for the mobile projection model. Protocol/authority ownership is unchanged.

Implementation update (2026-10-02): added the executable `kor.surface/1.0` owner-surface contract, revisioned mobile-surface API/sync, encrypted Android Room cache, World selector, owner-derived primary navigation + More, minimal landing-page rendering, dominant actions, bounded stats/items, safe HTTPS deep links, and Korio fallback activity. Owner actions remain owner-controlled and are never reported as completed by Kor.

# Changelog

## 0.4.0-spec — 2026-09-30

- aligned Kor normatively to the established Interaction Kernel `ik/1.1` envelope/Profile model;
- redefined **Korio** as a human-facing semantic projection of an IK interaction/protocol record;
- removed `korio_id` as canonical cross-system identity; introduced `projection_id` with IK `id` as canonical interaction identity;
- removed Kor-owned canonical correlation, causation, idempotency and authority semantics in favor of IK;
- replaced legacy Local Command with `PendingInteraction` containing a complete IK envelope plus Kor-local queue metadata;
- split IK protocol Receipts, Kor transport delivery receipts and execution evidence;
- recast Task Offers/role responses/contributions as Profile-aware interaction patterns rather than gateway-owned shadow workflows;
- recast QR mandate objects as Kor presentations of authority/credential/artifact material governed by IK/Profile/domain policy;
- made email a human projection/transport with optional portable canonical IK records, not a second Korio authority envelope;
- updated local relay to transport IK records/Korio projections without minting authority or canonical IDs;
- added complete Kor-supported IK Profile catalog/descriptors and payload schemas;
- added IK alignment and total-delivery contract documentation;
- removed phased/MVP product roadmap language: the specification describes the complete system;
- retained Kor 0.3 schemas/protocol notes under legacy migration directories;
- updated Ariane alignment so engineering conventions do not compete with IK semantics.

## 0.3.0-spec — 2026-09-30

Historical baseline retained for migration context. This version treated Korio as a transport-neutral operational envelope and is superseded by 0.4 alignment.

## 0.2.0-spec — 2026-09-30

Historical specification baseline.

## 0.1.0-spec — 2026-09-30

Initial documentation-first baseline.
