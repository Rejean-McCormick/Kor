# Kor Relay Protocol v1

**Protocol ID:** `kor-relay/1`

## Discovery

Android host advertises DNS-SD service `_kor._tcp` with opaque session ID, protocol major and short TLS/session fingerprint. No PII/project title is advertised.

## Join

The recommended bootstrap is a Kor Join QR containing session ID, version and full/compact fingerprint. Wi-Fi connection material is supplied by Android/system UI or a separate Wi-Fi QR as implementation permits.

## Secure session

1. TCP connect to discovered endpoint.
2. TLS/session-key handshake; client pins/verifies join fingerprint.
3. Client and relay exchange protocol capabilities.
4. User/device authentication according to session policy.
5. Server sends bounded session/context descriptors.
6. Client syncs authorized Korio IDs and payloads.

## Frames

Length-delimited canonical CBOR with maximum frame size. Frame classes:

```text
HELLO / CAPABILITIES
AUTH
KORIO
KORIO_ACK
RECEIPT
BLOB_OFFER / BLOB_CHUNK / BLOB_ACK
TRUST_BUNDLE_DELTA
SYNC_REQUEST / SYNC_RESULT
PING / PONG
ERROR
GOODBYE
```

Each frame includes session sequence and content digest. Privileged semantics remain in signed Korio/mandate objects, not in unauthenticated frame metadata.

## Backpressure

Relay advertises max in-flight frames/bytes. Senders must stop when window is exhausted. Large attachments are chunked/resumable and subject to quotas.

## Reconnect

A client presents session ID + last acknowledged sequence/Korio set. Relay deduplicates by Korio ID/digest. Session expiration forces a new join/auth handshake.
