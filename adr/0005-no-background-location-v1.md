# ADR-0005 — No permanent background location by design

**Status:** Accepted target  
**Date:** 2026-09-30

## Decision

Location sharing is an explicit Task-scoped session using Android foreground location service. Do not request `ACCESS_BACKGROUND_LOCATION` in the current design.

## Rationale

User transparency, battery, least privilege and Google Play policy fit.
