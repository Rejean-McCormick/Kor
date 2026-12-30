# ADR-0018 — Offline queue stores complete IK interactions

## Decision

Kor does not introduce an `InteractionDraft` class into IK. An offline consequential action is represented as a complete IK envelope stored in a Kor-owned pending-interaction queue until it can be transmitted/admitted.

## Consequences

Local queue state is separate from canonical envelope semantics. Interaction identity/idempotency remain stable across retries. `accepted` and `succeeded` remain distinct.
