# ADR-0001 — Mobile layer is not a second Work engine

**Status:** Accepted target  
**Date:** 2026-09-30

## Decision

Orgo remains authoritative for Signal, Case, Task, assignment and workflow state. Kor stores projections and mobile-specific coordination state only.

## Consequences

Offline UI must distinguish local intent from Orgo commitment. Kor Service/IK adapters submit interactions to owner boundaries instead of writing the Orgo DB directly. Some operations require reconciliation when network outcomes are ambiguous.
