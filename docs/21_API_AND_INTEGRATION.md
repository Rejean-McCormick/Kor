# API and Integration Contracts

## API style

The Kor Service API is a human-layer API around projections, sync, transports and device-local workflow. It is not a replacement IK protocol endpoint and is not a generic Orgo write API.

Canonical OpenAPI: [`../openapi/kor-service.openapi.json`](../openapi/kor-service.openapi.json).

## Core API groups

### Projections

```text
GET  /v1/korios/{projection_id}
GET  /v1/interactions/{interaction_id}/projections
GET  /v1/sync/projections
```

Returns Kor-owned human projections and local/user-visible reconciliation status.

### Mobile owner-surface projections

```text
PUT    /v1/mobile/surfaces/{surface_id}   If-Match required; `0` creates
GET    /v1/mobile/surfaces/{surface_id}
DELETE /v1/mobile/surfaces/{surface_id}
GET    /v1/sync/mobile-surfaces
POST   /v1/mobile/surfaces/{surface_id}/actions
```

These records accept `kor.surface/1.0`, backward-compatible `kor.surface/1.1` and the adaptive `kor.surface/1.2` implemented by Kor 0.7. All three versions are **presentation projections of owner structure**, not a Kor-owned domain model. Each record preserves the owner system/ref, World ref/title, owner navigation destination, minimal presentation, optional attention/promotion/continuation metadata, dominant/secondary actions, up to four orientation stats and a bounded relevant-item list.

The publishing adapter must already have resolved visibility and permissions. Kor additionally scopes storage to the authenticated tenant/subject, requires optimistic revision on updates, and never interprets publication as owner-domain authorization or workflow completion. Only HTTPS external deep links are admitted by this contract.
`POST /v1/mobile/surfaces/{surface_id}/actions` accepts only an `owner_action_ref` already declared by the current stored surface. Kor does not accept a client-authored domain payload here. The trusted deployment binding builds a complete canonical interaction from the authenticated principal + current owner surface, then normal IK validation/idempotency/transport rules apply. If the binding is absent, the endpoint fails closed.

### Proposed `kor.surface/1.2` integration additions

The endpoint family can remain stable while the representation evolves. A 1.2 publisher would additionally supply, as applicable:

- owner revision and `updated_at`;
- freshness policy/time bounds;
- attention class and interruption/dismissal policy;
- semantic `blocks[]`;
- device capability requirements and safe fallbacks;
- optional grouping keys for attention-slot deduplication.

Publisher adapters remain responsible for owner-side visibility/permission decisions. Kor validates representation shape and subject/tenant scope, but it does not infer a permission from the presence of a block/action.


### Human actions / IK submission

```text
POST /v1/interactions
GET  /v1/interactions/{interaction_id}/status
POST /v1/sync/pending
```

`POST /v1/interactions` accepts a complete IK envelope conforming to the pinned IK baseline or a narrowly typed Kor action endpoint that deterministically builds one. The API MUST NOT invent alternative authority/correlation/idempotency semantics.

### Email

```text
POST /v1/email/ingress
POST /v1/email/render
```

Ingress preserves raw source/provenance, parses transport metadata and maps explicit human reply syntax to a new Profile-specific IK interaction.

### Relay

```text
POST /v1/relay/sessions
POST /v1/relay/sessions/{id}/join
POST /v1/relay/sessions/{id}/deliveries
GET  /v1/relay/sessions/{id}/deliveries
```

These endpoints manage transport/cache only.

### Mandate presentation / verification

```text
POST /v1/mandate/presentations
POST /v1/mandate/verify
```

Verification returns an explicit assurance state and evidence/explanation. It does not mutate owner-domain state unless a separate IK interaction is created for a redeem/exercise operation.

### Device and preferences

```text
POST /v1/devices/register
DELETE /v1/devices/{id}
GET/PUT /v1/preferences
GET/PUT /v1/availability
```

Availability changes that must cross system boundaries emit IK Events after Kor commits Kor-owned state.

## IK adapter

The IK adapter validates against the pinned contract and Profile registry available to the deployment.

Outbound path:

```text
Kor action
→ build complete IK envelope
→ schema/Profile validation
→ authority material
→ idempotency/fingerprint when required
→ durable emission
→ target boundary
```

Inbound path:

```text
IK record
→ transport authentication
→ schema/Profile compatibility
→ Kor boundary admission
→ projection planning
→ device/email/relay delivery
```

Kor admission is distinct from target owner admission for commands Kor later forwards.

## Orgo integration

Kor never writes Orgo tables directly. Interactions that request Orgo effects use the appropriate admitted Profile. Orgo remains responsible for local transaction, optimistic concurrency, assignment races, outbox and reconciliation.

A Task Offer response follows:

```text
Kor → IK command orgo.task.offer.respond
    → Orgo admission
    → Orgo assignment transaction/race resolution
    → IK Receipt/Event
    → Kor projection refresh
```

## Kristal / Da'at integration

Field evidence and email source artifacts are referenced through `ArtifactRef` and owner contracts. When Kristal processing is required, the established IK/Da'at/Kristal boundary is used. Kor does not call a hypothetical “create truth” endpoint.

## EkoH integration

Qualification lookups/events carry explicit context and purpose. Responses/signals remain contextual. Absence of a signal does not automatically fail unless policy requires it.

## SemantiK Architect integration

Kor may request/receive semantic communication plans/packages through the established service contract. Returned content carries version/provenance references. On-device Kor performs bounded navigation and rendering, not authoritative semantic validation.

## Provider adapters

SMTP, push, voice, object storage and local hotspot implementations are anti-corruption adapters. Provider-specific IDs/statuses remain transport metadata.

## Error model

Errors distinguish:

- local validation failure;
- unsupported Profile/version;
- transport failure;
- IK admission rejection;
- idempotency conflict;
- authority failure;
- owner-domain conflict;
- artifact integrity/availability failure;
- degraded/offline verification.

The UI MUST NOT collapse these into a generic success/failure state when the distinction changes the user's next action.
