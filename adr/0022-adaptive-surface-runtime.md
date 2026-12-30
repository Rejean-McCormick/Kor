# ADR-0022 — Adaptive surface runtime

**Status:** Accepted — 2026-10-02

## Context

Kor 0.6 established the correct boundary: owner-derived World navigation plus a minimal phone projection. Scenario analysis showed that one fixed `title + action + stats + list` page grammar is not sufficient for investigation, learning, field capture, governance, coordination, after-action review and dissemination.

The solution must not introduce Kor-owned business modules or a recommendation engine that changes owner meaning.

## Decision

Kor 0.7 implements backward-compatible `kor.surface/1.2`.

1. `1.0` and `1.1` remain valid inputs.
2. Primary navigation remains owner-derived and stable.
3. `1.2` adds owner revision/freshness, attention/interruption policy and ordered semantic blocks.
4. Attention is lexicographic by owner meaning (A0–A7); convenience signals only order within a class.
5. Local seen/dismiss/snooze state is bound to the owner revision.
6. Safety/required attention cannot be locally hidden when policy forbids it.
7. Cross-World interruption is allowed only when explicitly projected by the owner and remains privacy-minimal.
8. Consequential input remains local-first until synchronized through the owner/IK boundary; local completion never invents owner success.
9. Device capabilities are resolved as required/preferred/optional with explicit degraded behavior.
10. Unsupported critical blocks fail closed for consequential actions and expose an accessible fallback.
11. App chrome is localized independently from owner-projected content locale/revision.

## Implemented block registry

`announcement`, `action`, `stats`, `list`, `checklist`, `form`, `capture`, `evidence`, `timeline`, `map`, `compare`, `discussion`, `media`, `relationship`, `status`.

Capture is implemented for photo, audio, file, QR and foreground location. Drafts/artifacts are encrypted locally, artifacts are digested and uploaded before an owner action references them.

## Security and authority consequence

Kor may optimize presentation and attention but MUST NOT infer owner permissions, urgency, factual truth, legal authority or business success. The service rechecks current surface revision/freshness and declared owner actions before submitting to the deployment binding.

## Consequences

- A single app adapts by composition rather than by creating scenario-specific Kor products.
- Older publishers can continue with 1.0/1.1.
- 1.2 publishers can express richer phone experiences without sending Android widgets.
- Deployment owner bindings and Konnaxion/Orgo publishers remain external trusted integrations; Kor fails closed if they are unavailable.
