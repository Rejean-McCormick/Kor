# Data Model

## Design rule

Kor persists human projections, transport state, device-local interaction state and Kor-owned preferences. It does not mirror owner databases as new canonical truth and does not duplicate the IK envelope schema under a Kor namespace.

## External canonical records

Kor treats these as external canonical contracts when used:

### IK Interaction Envelope

Canonical external record governed by IK `ik/1.1`.

Key fields used by Kor include `id`, `class`, `profile`, `source`, `target`, `subject`, `correlation_id`, `causation_id`, `idempotency_key`, `authority`, `data`, `artifact_refs`, `response`, `evidence` and extensions.

Kor generates bindings from the pinned IK contract rather than owning a forked schema.

### IK Receipt / QueryResult

External protocol records used to reconcile admission/query outcomes. Kor stores them as received records plus indexes, not as Kor-defined replacements.

### ArtifactRef

External boundary reference to owner-defined artifacts.

## Kor-owned entities

### OwnerSurfaceProjection cache

Kor stores a mobile projection record for owner-defined pages/navigation without taking ownership of the underlying object or navigation semantics. Executable contract: `schemas/owner-surface.schema.json` accepts backward-compatible `kor.surface/1.0`, `kor.surface/1.1` and `kor.surface/1.2`. The 1.2 form adds adaptive blocks, revision/freshness, interruption policy and capability metadata while preserving owner identity/authority.

```text
surface_id
surface_specversion
owner.system                 # konnaxion | orgo
owner.surface_ref
owner.deep_link?             # HTTPS only
audience.subject_ref
world.world_ref
world.title
navigation.destination_ref
navigation.stable_key?
navigation.label / icon? / group?
navigation.order
navigation.primary / primary_candidate?
navigation.parent_surface_ref?
presentation.title / announcement? / body?
attention?                   # explicit owner signal, not inferred domain truth
promotion?                   # eligible placements + bounded owner weight
continuation?                # resumable/progress/target
primary_action?              # navigate | owner_deep_link | owner_action
secondary_actions[0..4]
stats[0..4]
items[0..40]                 # item-level attention/promotion optional
created_at
expires_at?
```

`owner.surface_ref`, `world.world_ref` and `navigation.destination_ref` remain owner references. Kor may rank eligible presentation content for the phone but does not mint substitute domain identities. Primary navigation stays owner-derived/stable. `owner_action_ref` is only a declared capability: Kor queues the reference locally and the approved owner/IK binding must build and validate the canonical interaction before transport.


### Proposed OwnerSurfaceProjection additions — `kor.surface/1.2`

The 0.7 runtime adds presentation/adaptation metadata without changing canonical owner identity or authority. Conceptual additions:

```text
revision                         # owner-comparable revision token
updated_at
intent?                          # understand | learn | create | choose | act | coordinate | review | publish

freshness?
  observed_at?
  stale_after?
  expires_at?
  policy                         # informational | operational | safety_sensitive

attention?
  class                          # safety_critical | required | due | assigned | resumable | changed | pinned | optional
  reason?
  due_at?
  badge?

interruption?
  level                          # none | passive | notify | priority_notify | interruptive
  allowed_cross_world
  requires_acknowledgement
  expires_at?
  reason?

dismissal_policy?
  mode                           # forbidden | dismiss | snooze
  max_snooze_until?

blocks[]
  block_id
  kind                           # announcement/action/stats/list/checklist/form/capture/evidence/timeline/map/compare/discussion/media/relationship/status
  title? / summary?
  owner/artifact refs?
  actions[]?
  revision?
  fallback_text? / fallback_surface_ref?
  capability_requirements[]?
  accessibility?
```

`blocks[]` are semantic presentation primitives, not canonical owner object types. Unsupported critical blocks must have a safe fallback or fail closed for consequential actions.

### LocalUxState

Encrypted device-local presentation history, never an owner-domain record:

```text
key = surface_id
last_opened_at?
last_seen_at?                  # existing 0.6 compatibility
visit_count
pinned
dismissed_until?              # existing 0.6 compatibility
unfinished

# 0.7 runtime
seen_revision?
dismissed_revision?
snoozed_revision?
snoozed_until?
last_block_ref?
```

The Room row key is `SHA-256(surface_id)` so the plaintext surface identifier is not exposed as the local database primary key; the logical key and UX values remain inside the encrypted payload.

It may influence attention ordering and restoration only. In the 0.7 runtime, local attention state is revision-bound so a changed owner revision can reappear. It never changes permissions, deadlines, assignment, admission or outcome; local opening/dismissal never counts as owner acknowledgement.

### PendingOwnerAction

Offline-safe request to execute an action already declared by the current owner surface:

```text
local_queue_id
surface_id                     # encrypted request payload
owner_action_ref               # encrypted request payload
transport_state
admission_state
outcome_state
remote_interaction_id?
attempt_count
```

The device does not invent an IK envelope. The trusted server binding resolves the declared action into a canonical interaction and validates it before submission.

### KorioProjection

```text
projection_id
projection_specversion
interaction_ref
protocol_record_ref?
audience
presentation
human_timing?
actions[]
renderings[]
semantic_package_ref?
projection_digest?
created_at
expires_at?
```

`interaction_ref.id` points to the canonical IK interaction. Projection fields are optimized for human presentation and may vary by audience/locale.

### KorioRendering

```text
rendering_id
projection_id
media_type
locale
profile_version
content_ref or inline_content
digest
created_at
```

Rendered text is reproducible where practical. Security-sensitive renderings include the facts needed for a safe decision.

### PendingInteraction

```text
local_queue_id
ik_interaction_id
canonical_envelope_json
request_fingerprint?
created_at_local
transport_state
attempt_count
next_attempt_at?
last_delivery_id?
last_receipt_json?
last_error_code?
```

The envelope remains canonical IK shape. Local state is outside the envelope.

### KorDeliveryReceipt

```text
delivery_id
channel
projection_id?
ik_interaction_id?
accepted_at_transport?
delivered_at_transport?
peer_or_provider_ref?
digest?
metadata
```

This is not an IK Receipt.

### EmailArtifact

```text
email_artifact_id
raw_source_ref or bytes_digest
message_id
received_at
mime_inventory
trusted_auth_observations
interaction_id?
projection_id?
artifact_refs[]
```

Raw mail/source references are preserved for provenance according to privacy policy.

### RelaySession

```text
relay_session_id
host_device_id
network_session_ref
created_at
expires_at
policy_version
trust_bundle_version
participant_count
transport_state
```

No business authority is implied.

### RelayDelivery

```text
delivery_id
relay_session_id
sender_device_ref
recipient_scope
payload_type
payload_digest
ik_interaction_id?
projection_id?
accepted_at
forwarded_at?
```

### AvailabilityDeclaration

Kor-owned when configured as the availability authority:

```text
availability_id
subject_ref
starts_at
ends_at
categories
area_policy?
constraints?
version
updated_at
```

Changes published externally become IK Events under the applicable Profile.

### SemanticPackage

```text
package_id
package_version
content_digest
focus_concepts[]
concepts[]
relations[]
labels
salience_inputs
policy_tags
artifact/provenance refs
action refs
created_at
expires_at?
```

Coordinates/layout are local presentation state, not canonical semantic data.

### MandatePresentation

```text
presentation_id
subject_ref?
interaction_ref?
authority_context
credential_or_artifact_refs[]
proof_material
scope_summary
validity_summary
offline_verification_metadata
human_display
```

The presentation does not own the authority semantics.

### AdaptiveCaptureDraft — 0.7 runtime

A generalized local-first draft may back `capture` and `form` blocks before an owner-specific interaction/artifact is built.

```text
draft_id
surface_id / block_id
owner_action_ref?
field_values?
local_artifacts[]
location_sample?
created_at / updated_at
source_revision
submission_state
```

This is device-local UX state. Submission still resolves through the owner contract/Profile; draft existence never implies owner receipt.

### EvidenceDraft

```text
evidence_draft_id
subject_ref
local_artifacts[]
captured_at
capture_context
intended_profile
upload_state
artifact_refs[]
```

### LocationSession

```text
location_session_id
subject_ref
purpose
starts_at
ends_at
precision_policy
visibility_policy
state
last_sample?
```

Kor owns the user-controlled session experience unless an explicit owner contract says otherwise.

### DeviceRegistration

```text
device_id
subject_ref
public_key_ref
push_token_ref?
registered_at
last_seen_at
security_state
```

Device registration does not by itself grant owner-domain authority.

## Relationships

```text
IK Interaction 1 ── * KorioProjection
KorioProjection 1 ── * KorioRendering
IK Interaction 1 ── 0..1 PendingInteraction(local)
KorioProjection 1 ── * KorDeliveryReceipt
RelaySession 1 ── * RelayDelivery
SemanticPackage * ── * ArtifactRef / interaction refs
EvidenceDraft 0..* ── * ArtifactRef after upload
```

## No duplicated canonical fields

Kor MAY index copies of `profile`, `subject`, `correlation_id`, deadlines or domain refs for query performance. Such columns are derived indexes. The original IK record/owner projection remains the source of meaning.

## Schema evolution

Kor-owned schemas use their own semantic versions. IK schema/Profile versions remain externally pinned. Database migrations MUST preserve references to canonical IK IDs and owner-domain IDs.
