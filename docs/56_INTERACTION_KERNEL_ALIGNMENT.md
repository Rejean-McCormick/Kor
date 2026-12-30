# Interaction Kernel Alignment

## Status

Normative Kor architecture alignment to the established Interaction Kernel baseline.

Kor depends on IK; Kor does not redefine IK Core.

Referenced baseline concepts in the supplied IK snapshot:

- envelope `specversion = ik/1.1`;
- business classes `command`, `query`, `event`;
- protocol records `Receipt` and `QueryResult`;
- `ArtifactRef` / `ExportManifest` boundary objects;
- Profile descriptors carrying payload, authority, delivery and response semantics;
- reliability model: at-least-once delivery + idempotent processing + reconciliation;
- receiver-local authentication, validation, authorization and admission;
- no distributed cross-owner database transaction.

## Alignment law

```text
IK owns meaning and canonical interaction semantics.
Kor owns human experience, projection, delivery experience,
local interaction and field-execution UX.
```

This law resolves overlap in favor of IK.

## Canonical identity

The IK envelope `id` is the canonical cross-system interaction identity.

Kor IDs are scoped identities:

```text
IK id                         canonical interaction
  ├── projection_id           Korio projection/version
  ├── Message-ID              email representation
  ├── delivery_id             relay/channel delivery
  ├── notification_id         device notification
  └── local_queue_id          local persistence record
```

A transport/projection ID MUST NOT be used as canonical correlation or causation when the IK ID is known.

## Class semantics

Kor MUST preserve IK class semantics:

- `command`: asks a receiver to evaluate and possibly mutate receiver-owned state;
- `query`: asks for a projection/read;
- `event`: announces a fact already committed by the publisher.

A human-facing label such as “offer,” “alert,” “instruction,” “response” or “receipt” is presentation/domain vocabulary and does not create a fourth IK business class.

## Profile semantics

Profiles carry use-case semantics. Kor renderers are Profile-aware.

A Kor renderer MAY expose a friendly `presentation_kind` for iconography/copy, but that field is non-canonical and MUST NOT determine authority, idempotency or target mutation semantics independently of the Profile.

Kor-supported profile descriptors conform to the IK Profile schema and are cataloged in [`57_KOR_IK_PROFILE_CATALOG.md`](57_KOR_IK_PROFILE_CATALOG.md).

## Correlation and causation

Korio thread/grouping is derived from:

- IK `correlation_id`;
- IK `causation_id`;
- IK `subject`;
- owner-domain references;
- optional Kor presentation grouping.

Kor MUST NOT establish a competing causal graph with fields such as `reply_to`/`supersedes` as canonical semantics. Email `In-Reply-To` and `References` remain transport/thread hints. Where a human reply creates a new interaction, its canonical causal relationship is represented in IK.

## Idempotency

When a Profile requires idempotency, Kor MUST use IK `idempotency_key` and the IK request-fingerprint semantics supplied by the baseline.

Transport retry IDs are separate.

```text
same idempotency key + same semantic fingerprint
    => replay; no new logical effect

same idempotency key + different fingerprint
    => idempotency conflict
```

Kor MUST surface conflicts rather than silently generating a new effect.

## Authority

Kor never infers authority from possession, display or transport.

The IK model is preserved:

```text
sender transports authority claims
receiver authenticates
receiver validates schema/profile/trust
receiver authorizes locally
receiver admits or rejects
```

A Kor UI may explain authority status, but it does not itself make the decision canonical for another owner.

## Offline actions

IK does not define an `InteractionDraft` business class in the supplied baseline. Kor therefore does not invent one.

Instead Kor may construct a complete IK envelope locally and keep it in a Kor-owned pending queue until a suitable transport becomes available.

```text
PendingInteraction {
  local_queue_id
  envelope: <canonical IK envelope>
  transport_state
  attempts
  next_attempt_at
  last_receipt
  last_error
}
```

The envelope remains stable across retransmission except where an IK/Profile contract explicitly permits replacement. Local queue state is not part of the semantic request fingerprint.

## Receipts

Three different concepts must remain separate:

1. **IK Receipt** — protocol admission/processing record;
2. **Kor Delivery Receipt** — transport/channel delivery fact;
3. **Execution/field evidence** — domain or real-world checkpoint artifact/event.

The Android UI MUST label them distinctly.

## Artifacts and evidence

Kor uses IK `artifact_refs` when cross-system interactions reference files, source email, evidence, semantic packages or immutable owner exports.

`ArtifactRef` does not transfer:

- ownership;
- write permission;
- authority;
- epistemic validation.

Kor MAY cache authorized artifact bytes. Cache presence does not alter ownership.

## Kristal / Da'at

Kor does not directly create Kristal epistemic truth merely by collecting a human statement, email or image.

Where an interaction requires Kristal processing, it follows the established IK/Profile → Da'at → Kristal boundary or another explicitly established owner contract. Kor preserves references/provenance needed by that boundary.

## Owner-domain state

IK transports interactions and references; it does not become the authoritative operational database. Kor follows the same rule.

```text
human action
  → IK command
  → receiver-owned state transition
  → owner commits locally
  → Receipt/Event
  → Kor projection refresh
```

## Durable emission

Kor service boundaries SHOULD use a durable outbox/equivalent when they commit Kor-owned state and emit a cross-system interaction. Cross-owner effects are reconciled asynchronously.

## Compatibility

Kor records the pinned IK compatibility baseline in configuration/release metadata. A Kor release MUST declare which IK claims/profile versions it supports.

Unknown or incompatible required Profile/schema/security semantics fail closed for consequential actions.

## What remains Kor-owned

IK does not dictate:

- semantic constellation layout;
- typography, color, motion or haptics;
- Markdown wording;
- accessibility labels;
- notification cadence;
- local cache budgets;
- local hotspot UX;
- QR camera UX;
- email visual design;
- language selection;
- human action ordering/grouping;
- field capture ergonomics;
- local transport chunking/backpressure;
- projection salience.

Those are Kor responsibilities as long as they do not alter canonical meaning.

## Conformance rules

A Kor implementation is IK-aligned only if:

1. no Kor schema duplicates the IK envelope as a separately evolving canonical contract;
2. every boundary effect uses an admitted Profile or explicit non-IK boundary documented as such;
3. Korio projection identity is distinct from IK interaction identity;
4. local pending state does not imply remote acceptance;
5. authority decisions remain receiver-local;
6. transport receipts are not IK Receipts;
7. `accepted` is not rendered as `succeeded`;
8. owner systems remain authoritative for their state;
9. artifact references preserve owner and integrity semantics;
10. Kor Profile renderers are version-aware and fail closed where required.
