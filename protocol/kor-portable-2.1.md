# Kor portable bytes 2.1

This protects integrity and origin, not owner-domain authority.

- Deterministic CBOR as emitted by `cbor2.dumps(..., canonical=True)`. Decoding followed by re-encoding must reproduce the exact bytes; duplicate keys and trailing data are rejected.
- COSE tag 18 with `[protected_bstr, {}, payload_bstr, signature_bstr]`.
- Protected map exactly `{1: -7, 3: "application/kor-portable+cbor", 4: kid_bstr}`.
- Payload map exactly `{version: "kor-portable/2.1", audience: text, expires: integer_epoch_seconds, payload: bytes}`.
- Signature input: deterministic CBOR `['Signature1', protected_bstr, empty_bstr, payload_bstr]`.
- ES256/P-256/SHA-256; signature is 64-byte big-endian `r || s`.
- Trusted keys come from deployment policy; wrong key/algorithm/curve/audience/expiry/signature fail closed.
- Maximum portable object: 1 MiB. QR requires a much smaller separate deployment budget; 1 MiB is not claimed to fit a QR.

## Relay bytes

Four-byte unsigned big-endian length, excluding itself, then canonical CBOR with exact keys:

`v=2`, `session` text, `seq` nonnegative integer, `delivery_id` text, `type` allowlisted text, `digest` lowercase SHA-256 hex, `payload` bytes.

Length is at most 1 MiB. Require authenticated session and `seq > last_sequence`; persist replay state only after accepting safely. Reconnect requires a new session or retained sequence state. Transport dedupe is separate from canonical IK idempotency.

The HTTP relay API persists opaque payloads with transport receipts. The codec does not implement hotspot discovery or the TLS socket handshake. Those remain full-product release gates. The public test vector is `tests/fixtures/portable-vector.json`.
