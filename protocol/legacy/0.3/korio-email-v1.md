# Korio Email Transport Profile v1

This protocol note is a concise implementer companion to `docs/51_EMAIL_NATIVE_TRANSPORT.md`.

## Transport invariant

`korio_id` identifies the logical Korio. `Message-ID` identifies a specific email message representation.

## Required profile support

A conforming Kor email sender MUST support `Korio Minimal`:

```text
MIME-Version: 1.0
Content-Type: text/markdown; charset=UTF-8; variant=CommonMark
```

It MAY support `multipart/alternative` and a signed machine-readable Korio part.

## Recommended headers

Use standard RFC headers first. Convenience `X-Kor-*` headers MAY be added but are non-authoritative hints.

## Thread mapping

- outgoing reply: set `In-Reply-To` and `References` appropriately;
- inbound reply: map those identifiers to the associated Korio thread;
- never thread solely by normalized Subject.

## Action safety

Opening links is side-effect free. Consequential actions require an explicit authenticated mutation.

## Provenance

Store the raw message or source-store reference and SHA-256 digest before semantic extraction.
