# ADR-0016 — Kor service architecture aligns with Ariane conventions

**Status:** accepted for target specification.

## Decision

Kor service-side architecture adopts Ariane-style hexagonal ports/adapters, canonical contracts, immutable/versioned artifacts, fail-closed safety and release gates. Where Python service code is required, FastAPI/Pydantic/Uvicorn are the reference stack to align with the supplied Ariane implementation.

Android remains Kotlin/Compose.
