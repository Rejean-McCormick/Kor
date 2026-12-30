# Korio Email Transport Profile v2

## Invariant

Email renders/transports a Korio projection of a canonical IK interaction. SMTP identity is not canonical interaction identity.

## Headers

Recommended:

```text
X-Kor-Interaction-ID: <IK id>
X-Kor-Projection-ID: <projection_id>
X-Kor-Profile: <profile-id>/<version>
```

`Message-ID`, `In-Reply-To` and `References` retain RFC mail semantics.

## Required human part

Every actionable message carries a complete `text/markdown` or plain-text human representation sufficient to understand the action without machine attachments.

## Optional machine parts

A portable message may include:

- `application/korio+json` projection;
- canonical IK record using the deployment-approved IK media type/binding;
- authorized artifact parts/references.

The machine part is independently validated. Stripping it must not make the human message misleading.

## Reply mapping

Allowlisted reply syntax maps to a new Profile-specific IK interaction. Canonical causation/correlation is taken from the resolved original interaction, not solely from email thread headers.

## Safety

GET/open is non-mutating. Consequential actions require explicit human intent and Profile/authority validation.
