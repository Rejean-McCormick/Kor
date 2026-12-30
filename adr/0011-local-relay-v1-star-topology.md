# ADR-0011 — Local Kor uses a star relay topology

**Status:** Accepted target

## Decision

Local networking uses one Kor Relay with nearby clients rather than arbitrary multi-hop mesh.

## Rationale

Reduces battery cost, routing loops, reconciliation ambiguity, attack surface and Android transport complexity. Korio remains transport-neutral so future mesh adapters can be added.
