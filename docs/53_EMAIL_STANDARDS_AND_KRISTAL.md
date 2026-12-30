# Email Standards, Evidence and Kristal Mapping

## Guiding rule

Email is simultaneously a human transport and a potential source artifact. Mail standards provide useful evidence about routing, authentication and disposition, but they do not replace IK authority semantics or Kristal epistemic validation.

## Identity relations

```text
IK id                  canonical interaction identity
Korio projection_id    human projection identity
SMTP Message-ID        one email representation identity
In-Reply-To/References email threading evidence
```

Kor records the mappings explicitly.

## Trace fields

Received headers, provider trace IDs and delivery reports may be retained under privacy policy for operational diagnosis/provenance. They are untrusted or trust-scoped observations according to their origin.

## MIME as evidence container

Kor can preserve:

- raw RFC message bytes or immutable source-store reference;
- MIME part tree;
- per-part media type/charset/content disposition;
- attachment digests;
- embedded Korio projection;
- embedded IK record when present/allowed;
- authentication observations.

The raw email can be referenced as an owner artifact. Parsing/rendering does not destroy the source.

## Authentication evidence

SPF, DKIM, DMARC, ARC, S/MIME or OpenPGP results are recorded with the authority/trust boundary that produced or verified them.

Kor MUST NOT translate “DKIM passed” into “sender was authorized to perform this Orgo operation.” Operational authority still follows the interaction Profile and receiver policy.

## From email to IK

For ordinary inbound mail that is not already a portable Kor package:

```text
raw email
  ↓ immutable EmailArtifact
classification / explicit user or policy mapping
  ↓
new IK interaction under a specific Profile
  + ArtifactRef to raw source when needed
```

If mapping is ambiguous, Kor retains it as information requiring review rather than fabricating a privileged command.

## From email to Kristal

Kor does not directly assert epistemic truth.

When email content becomes relevant to Kristal:

```text
EmailArtifact / owner ArtifactRef
      ↓
IK interaction/profile to established owner boundary
      ↓
Da'at mapping/admission as established
      ↓
Kristal-native artifact/assertion workflow
```

The exact Kristal/Da'at Profile contract remains authoritative; Kor preserves source identity/digests/provenance so that downstream processing can point back to the exact email/part.

## Statements versus source facts

Examples:

- “message received at 14:22” can be a Kor transport/source observation;
- “DKIM passed for domain X” can be a scoped authentication observation;
- “the blue vehicle left at 14:20” is a claim contained in the email until validated under the appropriate knowledge/operational process;
- “Task completed” is not established merely because those words appear in email.

## Privacy

Raw messages can contain sensitive data beyond the extracted operational facts. Retention, indexing and Kristal handoff must minimize disclosure and respect reader/permission policy.
