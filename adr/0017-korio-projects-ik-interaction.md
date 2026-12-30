# ADR-0017 — Korio is a human semantic projection of IK

## Decision

A Korio is a human-facing semantic projection of a canonical Interaction Kernel interaction or protocol record. IK `id` is canonical cross-system identity. Kor owns only `projection_id` and human presentation/rendering state.

## Consequences

- `korio_id` is removed as canonical cross-system identity;
- Korio does not own authority/correlation/causation/idempotency semantics;
- different transports can render one IK interaction without creating new canonical interactions;
- human actions create new Profile-specific IK interactions;
- legacy Korio v1 envelopes remain migration inputs only.
