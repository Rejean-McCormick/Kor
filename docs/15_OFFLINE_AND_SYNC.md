# Offline and Synchronization

## Objective

Kor remains useful without Internet while preserving canonical IK and owner-domain semantics. Offline capability is extensive; offline authority is never implied merely by local availability.

## Local package

Kor may cache, under policy and storage limits:

- Korio projections/renderings;
- complete IK envelopes/protocol records needed for current work;
- owner-domain projections (Task/Case/assignment summaries);
- semantic neighborhoods and labels;
- authorized artifact bytes plus `ArtifactRef` metadata;
- trust bundles/revocation snapshots;
- user availability/preferences;
- mandate presentations;
- local relay peer/session metadata;
- pending interactions;
- evidence drafts/upload state.

Each cached object records version, source, freshness and authorization metadata sufficient to avoid presenting stale data as current truth.

## Pending interaction queue

An offline human action that will cross a system boundary is converted into a complete IK envelope as early as practical and stored in a Kor queue.

Canonical schema: [`../schemas/pending-interaction.schema.json`](../schemas/pending-interaction.schema.json).

```text
local_queue_id
IK envelope
created_at_local
transport_state
attempt_count
next_attempt_at
last_transport_id?
last_ik_receipt?
last_error?
```

The queue metadata is Kor-owned. The envelope is governed by IK/Profile semantics.


## Offline owner-action references

For a `kor.surface/1.1` `owner_action`, Android may queue the already-declared `{surface_id, owner_action_ref}` locally when Internet is unavailable. This queue is Kor-local UX/transport state and is encrypted at rest. It is deliberately **not** a client-authored IK envelope.

When connectivity returns, Kor sends the reference to the Kor Service. The trusted deployment binding resolves the current owner surface and authenticated principal into the complete canonical IK interaction, validates it, and enters the normal interaction queue. The client then tracks transport, admission and outcome separately. A stale/deleted surface or undeclared action is rejected rather than guessed.

## Stable identity and idempotency

Retries reuse the same semantic interaction and required `idempotency_key`. Kor MUST NOT create a new logical effect simply because a network attempt timed out.

Where IK Reliable semantics apply, request fingerprinting follows the canonical IK algorithm/profile. Kor-specific local queue metadata is excluded from semantic fingerprinting.

## Local state language

The UI distinguishes at least:

- **Saved locally** — data exists only on this device;
- **Queued** — a valid interaction is waiting for transport;
- **Relayed locally** — a local transport accepted the package;
- **Sent** — a transport attempt completed sufficiently to await protocol result;
- **Accepted** — IK receiver admitted/accepted according to the Receipt semantics;
- **Rejected** — receiver rejected/admission failed;
- **Confirmed** — authoritative owner-domain state/event confirms the relevant result;
- **Conflict** — replay/admission/domain reconciliation requires human or owner resolution;
- **Failed** — no automatic safe continuation remains.

`Accepted` is never shown as `Completed` by default.

## Synchronization directions

### Pull / projection refresh

Kor refreshes:

- owner-domain projections;
- new IK Events/Receipts relevant to the subject;
- Korio projections;
- semantic packages;
- artifact availability;
- trust/policy bundles;
- transport delivery state.

### Push / interaction emission

Kor transmits pending IK interactions through the configured boundary adapter. Consequential commands use explicit target and authority material required by their Profile.

## Relay synchronization

When Internet is unavailable, a Kor Relay may transport complete pending IK envelopes and their Korio projections between authorized participants.

Relay receipt means only that the relay accepted/forwarded transport data. It does not mean the target IK participant accepted the interaction.

A later Internet-connected node may forward the same canonical envelope. Dedupe relies on interaction identity/idempotency rather than rewriting the request.

## Conflict model

Kor does not resolve another owner's mutable state by last-write-wins.

Examples:

- two offline users accept one Task Offer → Orgo admits at most the allowed assignment effect; losing clients reconcile to authoritative result;
- expired offer accepted offline → target may reject due to Profile/domain time policy;
- mandate revoked while offline → local display remains `VALID_OFFLINE_UNCONFIRMED`; online owner may reject;
- stale task revision → target may return conflict/current revision; Kor refreshes and explains;
- idempotency key reused with changed semantic request → surface IK idempotency conflict.

## Ordering

Kor may maintain transport ordering and local timestamps for UX, but canonical causality uses IK `causation_id`/`correlation_id` and Profile-defined ordering rules.

Local hybrid/logical clocks MAY assist deterministic UI ordering or relay queues; they MUST NOT replace IK causation or owner-domain revisions.

## Offline authority

A cached credential/trust bundle can support local verification under explicit policy. It does not make unknown revocation/global state magically current.

If a deployment permits genuinely delegated local authority, the authority claim and scope must be expressible and verifiable under the relevant IK Profile/domain contract. “The phone was offline” is never sufficient authority.

## Evidence offline

Evidence capture stores immutable local source bytes/digests and metadata before upload where possible. Later submission references those artifacts through the proper owner/Profile contract. A local image/file is evidence material, not automatically a validated Kristal assertion.

## Deletion and retention

Logout/account removal clears or cryptographically renders inaccessible user-scoped caches according to policy. Relay caches expire aggressively unless explicit operational policy requires longer retention.


## Freshness-aware offline projection — 0.7 runtime

Offline availability and freshness are separate. A surface may be cached and readable while no longer being current enough for a safe operational action. The 0.7 runtime uses owner revision/freshness metadata and explicit local presentation states.

```text
cached + fresh    → normal offline reading/actions allowed by policy
cached + aging    → show age where material
cached + stale    → warn; restrict actions according to owner policy
cached + expired  → do not execute consequential action unless an explicit offline delegation permits it
freshness unknown → state uncertainty; never imply online-current
```

Local `seen`/`dismissed` state binds to a revision token. A newly synchronized revision can re-enter attention even if the same `surface_id` was previously seen or dismissed.

Capture blocks use durable local drafts. Photo/audio/file/location capture follows:

```text
local encrypted draft → queue → upload/relay → owner artifact/reference → owner outcome
```

Kor must preserve the distinction between local capture, transfer, admission and owner attachment/verification. Optional media prefetch may degrade under resource constraints; pending actions/evidence may not be silently evicted.
