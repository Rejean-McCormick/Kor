# Total Delivery Contract

## Principle

Kor is specified and accepted as a **complete system**. This repository does not define an MVP, phased product scope or architecture that becomes valid only after later stages.

All capabilities in the specification are part of the target contract:

- IK alignment and Profile-aware interaction adapter;
- Korio projections and deterministic rendering;
- Android application with stable owner-derived navigation and adaptive mobile surface composition;
- email and Markdown participation;
- semantic constellation;
- offline queue/reconciliation;
- local Kor Relay;
- availability and contextual qualification;
- task/role offers and responses;
- QR mandate presentation/verification;
- evidence capture plus adaptive form/checklist/capture/timeline/map/compare/media/detail primitives;
- location sessions;
- notifications and voice escalation;
- accessibility/localization;
- privacy/security/operations;
- complete release and conformance gates.

## Delivery rule

Engineering work may be parallelized, dependency-ordered and integrated incrementally, but those are implementation scheduling choices, not reductions of product scope.

A release claiming conformance to `0.4.0-spec` MUST satisfy the complete applicable release requirements and may not call a missing required subsystem “out of scope” merely because it would have belonged to a later phase in an older document.

## Dependency ordering is not product phasing

Some components have technical prerequisites. For example:

```text
IK bindings/profile catalog
      ↓
interaction adapter
      ↓
projection/rendering + pending queue
      ↓
email / Android / relay / QR / field flows
```

This ordering exists to maintain correctness. It does not redefine the product into partial editions.

## Integration completeness

A complete build must prove the cross-surface invariants, not only isolated feature success.

Examples:

- a Task Offer delivered by email and Android references the same IK interaction;
- accepting it through either transport emits the same Profile semantics and idempotent logical effect;
- offline acceptance remains visibly pending until IK/owner confirmation;
- relay delivery cannot create authority;
- QR verification cannot bypass Profile/domain authorization;
- evidence captured offline preserves artifact integrity/provenance through reconciliation;
- constellation, list and Markdown views express the same decision-relevant facts;
- accessibility alternatives can complete the same permitted actions;
- `accepted` and `succeeded` remain distinct across UI, logs and tests;
- adaptive block rendering preserves owner meaning and has safe fallbacks for unsupported critical content;
- attention-class precedence cannot be overridden by optional engagement/promotion signals;
- cached operational content exposes freshness/staleness and does not become more authoritative offline.

## Conformance over feature flags

Feature flags MAY control operational rollout, provider availability or organization policy. They MUST NOT alter protocol meaning, ownership boundaries or silently remove required safety behavior.

A disabled provider must have explicit degraded behavior. A disabled capability must not cause another subsystem to impersonate its authority.

## Release readiness

The complete release gate is defined by [`49_RELEASE_REQUIREMENTS.md`](49_RELEASE_REQUIREMENTS.md), [`23_TEST_AND_ACCEPTANCE.md`](23_TEST_AND_ACCEPTANCE.md), security/privacy requirements and IK/Profile conformance.
