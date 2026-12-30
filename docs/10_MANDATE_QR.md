# QR Mandate Presentation

## Purpose

Kor can display and scan QR presentations that help a person prove or inspect scoped authority in the field.

The QR is a **presentation mechanism**, not an independent Kor authority model.

## Authority source

The underlying authority comes from the relevant IK Profile/domain policy and referenced credential/artifact/issuer material. The receiver/verifier authenticates, validates, authorizes and admits locally.

## Presentation design

Canonical Kor schema: [`../schemas/mandate-presentation.schema.json`](../schemas/mandate-presentation.schema.json).

A presentation may bind:

```text
presentation_id
interaction_ref?
subject/holder reference?
authority context
issuer/proof material
credential/artifact refs
scope summary
valid-from / valid-until
offline verification metadata
human display fields
```

## Minimum disclosure

The QR should disclose only what the verifier needs for the requested operation. Prefer yes/no scoped proofs or references over full credential portfolios where feasible.

## Holder binding

High-value mandates should bind to a subject/device/holder verification method appropriate to policy. A copied QR screenshot must not automatically grant the same authority to another person.

## Online verification

Online verification can check:

1. syntax/version;
2. signature/proof integrity;
3. issuer/trust;
4. holder binding;
5. validity interval;
6. requested scope;
7. current revocation/redeem state;
8. required owner/Profile policy;
9. artifact integrity when referenced.

A successful presentation verification still does not mutate owner-domain state unless an explicit command/redeem interaction is performed.

## Offline verification

Offline mode uses cached trust/policy/revocation material and returns a reduced-assurance state when current remote facts cannot be confirmed.

```text
VALID_OFFLINE_UNCONFIRMED
```

must never be displayed as equivalent to `VALID_ONLINE`.

## Redeem / exercise

If exercising a mandate changes authoritative state (single-use pickup, handoff, access grant), Kor creates the appropriate IK command under the domain Profile. The owner performs the transition and returns Receipt/Event/state.

```text
scan/present
  ↓ local verification
explicit exercise action
  ↓ IK command with authority claims/proofs
owner admission + redeem
  ↓ confirmation Event/Receipt
Kor display update
```

## Printed QR

Printed presentations are supported when policy permits. They require bounded validity and a verification model appropriate to inability to update the paper after issuance.

## QR contents

Compact CBOR/COSE or URI/reference encodings may be used by versioned signing profiles. The QR payload MUST identify its version and verification method. Unknown security-critical versions fail closed.

## Privacy and accessibility

Kor provides non-visual text describing what the QR authorizes and its expiry. QR scanning is never the only accessible path when an alternative verification method is required by policy/accessibility needs.
