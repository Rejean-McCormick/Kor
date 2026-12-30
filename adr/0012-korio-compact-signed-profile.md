# ADR-0012 — Compact portable packages use canonical CBOR + COSE-compatible integrity

**Status:** Accepted, clarified by ADR-0017

## Context

Kor needs compact portable representations for QR, local relay and constrained offline exchange. Korio itself is now a human-facing projection of an IK interaction/protocol record; it is not an authority-bearing protocol envelope.

## Decision

When a compact portable package is required, Kor MAY use deterministic CBOR and a versioned COSE-compatible ES256 integrity/signature profile for:

- Korio projection packages;
- mandate presentation packages;
- relay frames;
- portable canonical IK records when the IK/Profile/domain contract permits such packaging.

JSON remains the human/debug/cloud representation where appropriate.

A Korio-package signature proves only the properties defined by that signing profile (for example package integrity and origin binding). It MUST NOT create or substitute IK/Profile/domain authority. When the portable package contains authority material, that material is interpreted and admitted under the applicable canonical authority contract, not under Korio signing semantics.

## Consequences

- compact QR/local payloads remain possible;
- canonical interaction identity remains the IK `id`;
- `projection_id` and relay IDs remain presentation/transport identities;
- cryptographic algorithm rotation is protocol-versioned and allowlisted;
- verification UI must distinguish package integrity from authority validity and owner-confirmed outcome.
