# Email as a Native Korio Transport

## Architectural principle

Email is a first-class **human transport/rendering** for Korio. It is not the canonical interaction protocol itself.

```text
IK interaction / protocol record
            ↓
      Korio projection
            ↓
       MIME rendering
            ↓
          person
```

The same canonical IK interaction can be rendered in Kor Android, email, Markdown, voice or semantic constellation.

## Required user experiences

### Read entirely in email

A recipient can understand the decision-relevant content without installing Kor when policy permits email participation.

### Open in Kor

A deep link resolves the referenced IK interaction/Korio projection and opens richer authorized context. Opening the link is navigation, not acceptance or other consequential effect.

### Reply by email

Approved deterministic reply syntax (for example `ACCEPT`, `DECLINE`, structured answers or a signed response form) is parsed into a **new IK interaction** under the action's Profile.

## Identity

Recommended metadata:

```text
X-Kor-Interaction-ID: <IK id>
X-Kor-Projection-ID: <projection_id>
X-Kor-Profile: <profile-id>/<version>
```

SMTP `Message-ID` identifies the email representation. It MUST NOT replace the IK `id`.

`In-Reply-To` and `References` preserve email client threading. Canonical causal relation is represented using IK `causation_id`/`correlation_id` in the new interaction.

## MIME delivery profiles

### Minimal

```text
text/markdown; charset=UTF-8
```

Low-bandwidth complete human rendering.

### Compatible

```text
multipart/alternative
  text/plain
  text/markdown
  text/html
```

### Portable rich

```text
multipart/mixed
  multipart/alternative
    text/plain
    text/markdown
    text/html
  application/korio+json            # projection
  application/ik+json?              # canonical IK record when allowed
  artifact parts/references?         # authorized only
```

The precise media type for embedded IK must follow the deployed IK binding/registry; Kor MUST NOT invent an incompatible canonical encoding.

## Human body requirements

A consequential email should include, as applicable:

- clear title/context;
- what is requested or reported;
- important deadlines/validity;
- who/which organization is requesting it when disclosure permits;
- exact safe response syntax;
- explanation that transport delivery is not business completion;
- provenance/authority inspection link where useful;
- safe fallback if Kor is not installed.

## Action safety

- GET/open links are non-mutating.
- Consequential links require explicit confirmation/authentication.
- Reply parsing is allowlisted by Profile and action.
- Free-form mail is never silently interpreted as a privileged command when meaning is ambiguous.
- Expired/revoked/unsupported interactions render a clear non-actionable state.

## Ingress mapping

Example task-offer reply:

```text
email reply: ACCEPT
       ↓
verified ingress + thread lookup
       ↓
resolve original IK interaction/profile
       ↓
build orgo.task.offer.respond command
       ↓
correlation_id / causation_id from canonical interaction
       ↓
idempotency key derived/stored according to Profile
       ↓
IK/Orgo admission
```

Repeated delivery of the same reply must not create repeated logical effects.

## Provenance

Kor preserves source email evidence as an `EmailArtifact` and/or external `ArtifactRef` according to storage/privacy policy:

- raw message or immutable store reference;
- digest;
- received time;
- MIME inventory;
- SMTP `Message-ID`;
- trusted authentication observations;
- relationship to IK interaction/projection.

Authentication metadata proves only what the trusted mail boundary can establish. It does not make message-body claims epistemically true.

## Delivery status

SMTP acceptance, DSN, MDN/read receipt and provider callbacks are transport facts. They are stored as Kor delivery/evidence records and MUST NOT be rendered as IK/business success unless the relevant canonical interaction separately confirms that outcome.

## Attachments

Attachments follow minimum disclosure, malware scanning, type/size policy, digesting and artifact ownership rules. Where an attachment crosses a system boundary, prefer `ArtifactRef` and immutable owner storage rather than embedding uncontrolled mutable files in protocol state.

## Security

Mail transport uses modern TLS/provider security where available. DKIM/SPF/DMARC/ARC and optional message-level crypto are preserved as evidence. High-value actions still undergo IK/Profile/receiver authorization.

## Low bandwidth

`text/markdown` remains the complete baseline. HTML, inline imagery and machine parts are enhancements. A recipient on a constrained client must not lose the core requested action or critical warning.
