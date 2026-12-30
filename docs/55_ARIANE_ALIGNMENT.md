# Ariane Alignment

## Decision

Kor server/platform engineering SHOULD align with useful Ariane conventions for ports/adapters, anti-corruption layers, immutable artifacts, fail-closed safety and release gates.

Ariane alignment is subordinate to the canonical interaction boundary:

> **Ariane shapes implementation engineering; IK defines canonical cross-system interaction semantics where adopted.**

## Adopted engineering principles

1. hexagonal architecture / ports and adapters;
2. provider anti-corruption layers;
3. generated/versioned external contract bindings;
4. immutable/content-addressed artifacts where appropriate;
5. deterministic derived projections where practical;
6. explicit version pins/registries;
7. fail-closed authority/safety ambiguity;
8. explicit approval boundaries for consequential operations;
9. evidence/explainability;
10. CI release gates.

## Important correction from Kor 0.3

Kor no longer treats “Korio/domain contracts” as a canonical cross-system IR parallel to IK.

The service core separates:

```text
external canonical interaction contract: IK
Kor-owned application model: projections / delivery / local UX state
owner-domain contracts: Orgo / Da'at / Kristal / EkoH / others
```

## Reference service stack

Where Python service code is required, the reference direction remains:

```text
Python 3.14 family
FastAPI
Pydantic v2 / settings
Uvicorn
httpx
JSON Schema + OpenAPI
pytest
structured logs + OpenTelemetry-compatible instrumentation
```

Android remains Kotlin/Compose.

## Logical service shape

```text
                    Kor application core
          projection / delivery / local policy
                           │ ports
      ┌────────────────────┼────────────────────┐
      ▼                    ▼                    ▼
 IK binding/adapter     SMTP/MIME           Relay/push/voice
      │
 versioned owner Profiles / participant boundaries
```

The core can depend on generated interfaces/types for the pinned IK baseline but not on a forked Kor copy of the IK schema.

## What alignment does not mean

- Ariane does not own Orgo Tasks/Cases.
- Ariane does not replace IK.
- Ariane does not validate EkoH expertise.
- Ariane does not replace Kristal/Da'at semantics.
- a common Python stack does not justify a monolith.
- Ariane graph/UI concepts do not automatically become Kor semantic-human concepts.

## Artifact registry pattern

Kor may apply immutable registry patterns to:

- semantic packages;
- trust bundles;
- rendering profile releases;
- Kor-owned projection schemas;
- Android/offline policy packages;
- organization presentation policy.

IK Core/Profile dependencies are pinned as external contract dependencies rather than republished as Kor-owned artifacts.

## Fail-closed examples

- unsupported IK/Profile version → no consequential action;
- invalid authority claim → no privileged command;
- expired QR scope → no authorization;
- unknown online revocation state → reduced offline assurance;
- untrusted email authentication observation → preserve as data, not authority;
- semantic policy version unavailable → do not expose restricted content;
- conflicting offline acceptance → show conflict until owner resolves.

## Target layout

```text
services/kor/
  src/kor/
    application/
      projections/
      delivery/
      sync/
      field/
    ports/
    adapters/
      ik/
      email/
      orgo_profile_bindings/
      relay/
      push/
      voice/
      storage/
    api/
    contracts/          # Kor-owned contracts only

packages/ik-bindings/   # generated from pinned canonical IK source
packages/korio/         # projection/rendering codecs
profiles/               # Kor-supported IK Profile descriptors/payloads
```
