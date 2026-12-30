# ADR-0007 — Human Task Offer remains separate from Task status

## Decision

An Orgo Task Offer is represented at the cross-system boundary by an admitted IK Profile/Event/Command pattern and at the human boundary by a Korio projection. It MUST NOT add states to canonical Orgo `Task.status`.

Offer response becomes a new IK command; Orgo remains responsible for assignment/race resolution.
