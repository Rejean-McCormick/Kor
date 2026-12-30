# Email Transport, Ingress and Offline Import

## Native Korio email

A Korio projection can be rendered as Markdown/plain/HTML and delivered by SMTP/MIME. The recipient may read it in email, reply under the permitted action grammar or open the same referenced **IK interaction** in Kor.

## Ordinary inbound email

Ordinary email is preserved first as an immutable `EmailArtifact`/source reference. Classification or explicit user action may then create a new Profile-specific IK interaction.

Ambiguous text is never silently promoted to a privileged command.

## Reply path

```text
email reply
→ source/auth/thread validation
→ resolve original IK interaction/projection
→ parse allowlisted action syntax
→ build new IK envelope
→ queue/transmit
→ owner admission/reconciliation
```

Repeated provider delivery must not create repeated logical effects.

## Android share/open

Shared files/`mailto`/open intents enter a preview screen showing what will be submitted, target context and privacy impact before a new interaction is created.

## Offline import

Files/messages imported offline retain source digests and local status. Any cross-system action becomes a `PendingInteraction`, not a legacy Kor Local Command.

## Safety

- no consequential GET links;
- no authority inferred from sender address alone;
- preserve transport authentication evidence without overclaiming it;
- malware/type/size checks for attachments;
- minimum disclosure;
- explicit Profile mapping for actions.
