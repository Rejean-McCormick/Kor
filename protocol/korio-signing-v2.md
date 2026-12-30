# Korio Projection Signing Profile v2

## Purpose

Protect projection/package integrity and bind a human rendering to its referenced canonical interaction. This profile does not create a replacement authority model.

## Protected projection fields

At minimum when signed:

```text
projection_specversion
projection_id
interaction_ref.id
interaction_ref.profile
intended audience/context when security-relevant
rendering digest(s)
created_at / expires_at when present
```

## Encoding

Use a versioned canonical encoding profile (for example canonical CBOR/COSE or canonical JSON/JWS) explicitly selected by deployment policy. No implicit algorithm negotiation.

## Verification result

Verification reports:

- signature/integrity validity;
- signer identity/trust scope;
- projection expiry/audience checks;
- binding to the referenced IK interaction/profile.

It does **not** report that the requested domain action is authorized. The target receiver performs IK/Profile/domain authorization.
