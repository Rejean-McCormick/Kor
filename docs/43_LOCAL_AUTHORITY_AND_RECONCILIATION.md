# Local Authority and Reconciliation

## Problem

Kor is designed for disconnected field work, but connectivity loss must not create fictitious authority or a second owner-domain state machine.

## Authority sources

Authority for a consequential cross-system interaction comes from the established IK/Profile/receiver policy plus owner-domain rules. Possible inputs include authenticated subject identity, signed/delegated claims, organization policy, credential/artifact references and bounded offline delegations.

The following are never sufficient authority on their own:

- possession of a Korio;
- possession of a phone;
- being Kor Relay host;
- receiving an email;
- knowing a QR payload;
- having cached stale owner state.

## Offline interaction

Kor creates a complete IK envelope locally and labels it pending until a receiver can admit it.

A pending interaction has one canonical IK `id`. Transport retries, relay hops and email gateways do not create new logical interaction identity.

## Delegated offline authority

Where a domain permits local execution before the normal online owner can be reached, the delegation must be explicit and verifiable. It should constrain:

```text
issuer / authority kind
subject/holder
target capability or owner context
allowed Profile/operation/scope
validity interval
resource/location/amount constraints if applicable
revocation freshness policy
delegation depth if any
offline execution/redeem rules
```

Kor can present/verify this material, but the semantics belong to the relevant IK Profile/domain policy.

## Causality and ordering

Canonical interaction relationship uses IK `correlation_id` and `causation_id`. Owner-domain revisions remain canonical for mutable records.

Kor may store local monotonic/logical timestamps for UX and relay ordering, but those values do not supersede IK causality or owner revisions.

## Reconciliation states

```text
LOCAL_ONLY
QUEUED
TRANSPORTED
ACCEPTED
REJECTED
OWNER_CONFIRMED
COMPLETED
CONFLICT
FAILED
```

`ACCEPTED` means the receiver accepted/admitted processing according to the returned protocol semantics; it does not by itself mean business completion.

## Merge strategy

Kor reconciles by object type:

- IK envelope: immutable logical request/fact record;
- Korio projection: regenerate/update from canonical interaction + current authorized context;
- owner projection: replace/reconcile against owner revision/state;
- availability: Kor-owned versioned state if Kor is configured as owner;
- evidence draft: append/upload artifacts; never overwrite immutable captured source silently;
- relay delivery: append transport facts;
- semantic layout: local presentation state may merge independently.

No generic last-write-wins rule applies to owner-domain work state.

## Evidence preservation

When a pending action fails or conflicts, Kor preserves the attempted envelope, human-entered data and artifact digests according to retention/privacy policy so that audit/recovery can explain what happened.
