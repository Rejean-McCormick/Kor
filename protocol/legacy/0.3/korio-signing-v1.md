# Korio Signing Profile v1

Authority-bearing Korios use a deterministic protected representation.

## Protected fields

At minimum:

```text
protocol
korio_id
kind
created_at
expires_at
origin
context digest
 audience digest
policy digest
payload media type + payload digest/reference
correlation identifiers that alter semantic relationship
```

Delivery/open timestamps are receipts and are not inserted into the origin signature.

## Encoding

Preferred compact representation is deterministic CBOR. Cloud JSON is a projection and must reconstruct/verify against the canonical protected representation rather than relying on JSON member order.

## Algorithm

V1 baseline is ES256 with issuer/key allowlisting. `kid` identifies the public key in the applicable trust bundle.

## Verification result

```text
signature_valid
issuer_trusted_for_context
not_before/expiry valid
payload digest valid
policy understood
```

Signature validity alone never implies the sender is authorized for the requested action.
