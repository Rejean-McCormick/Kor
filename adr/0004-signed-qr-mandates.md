# ADR-0004 — Signed QR mandates

**Status:** Accepted target  
**Date:** 2026-09-30

## Decision

QR mandate content is a signed compact credential using standard CBOR/COSE building blocks, with explicit expiry, scope, issuer and usage policy. Online verification adds revocation/redeem checks; offline verification is explicitly unconfirmed for global freshness.
