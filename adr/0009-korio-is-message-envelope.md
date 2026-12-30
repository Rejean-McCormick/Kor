# ADR-0009 — Korio is the operational message envelope

**Status:** Superseded by ADR-0017.

## Historical decision

Kor 0.3 treated Korio as a transport-neutral operational message envelope with its own canonical-ish identity, correlation and authority metadata.

## Reason for supersession

The established Interaction Kernel already owns canonical cross-system envelope/Profile semantics. Maintaining a second Kor envelope would duplicate identity, causality, idempotency and authority concepts.

See ADR-0017.
