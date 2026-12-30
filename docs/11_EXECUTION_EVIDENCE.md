# Execution Evidence and Checkpoints

## Principle

A Task reaching a particular Orgo state does not automatically prove that a real-world outcome occurred. Kor captures evidence material and checkpoint observations while preserving owner and epistemic boundaries.

## Evidence material

Possible classes:

- photo/video/audio where policy permits;
- document/file;
- QR verification/exercise record;
- signed receipt;
- human observation/answer;
- measurement;
- location sample within a consented session;
- timestamp/device capture metadata;
- external owner artifact reference.

## Local draft lifecycle

```text
capture
  ↓
local immutable bytes/digest + metadata
  ↓
EvidenceDraft
  ↓ upload/owner storage when possible
ArtifactRef
  ↓
IK command under relevant owner Profile
  ↓
owner intake / validation / downstream processing
```

Kor does not label material as validated Kristal knowledge merely because capture/upload succeeded.

## Artifact integrity

Files are hashed, type/size checked and stored/uploaded according to owner policy. Artifact references record integrity metadata where supported. Locators never embed credentials.

## Expected evidence

Work projections may list required/optional evidence derived from owner policy. Kor can block a local “submit completion” action when mandatory local fields are absent, but final admission remains the target owner's responsibility.

## Immutable checkpoints

When a real-world checkpoint is recorded, preserve immutable event/evidence identity and source digests. Corrections are new records/interactions linked causally; do not rewrite signed historical evidence silently.

## Completion flow

```text
human captures required evidence
→ artifacts uploaded/referenced
→ IK command orgo.work.status.submit or orgo.evidence.submit
→ Orgo validates/admit domain transition
→ committed owner state
→ IK Receipt/Event
→ Kor updates human projection
```

## Kristal boundary

If evidence enters an epistemic workflow, use the established IK/Da'at/Kristal path. Kor preserves raw source provenance and `ArtifactRef`s; it does not bypass epistemic admission.

## Offline

Offline capture remains local with integrity metadata. Submission is queued as a pending IK interaction. UI distinguishes **captured locally** from **received by owner** and **accepted/validated**.
