# Reference Architecture Diagrams

## Canonical mobile projection boundary

```text
                         HUMAN
                           │
                           ▼
                    KOR PHONE VIEW
       World + projected navigation + minimal pages
                           │
            ┌──────────────┴──────────────┐
            ▼                             ▼
       Konnaxion                       Orgo
   Worlds/navigation/domain       business UI/work state
            │                             │
            └──────────────┬──────────────┘
                           │
                    owner contracts
                    / IK where adopted
                           ▼
                  INTERACTION KERNEL
                           │
             ┌─────────────┼─────────────┐
             ▼             ▼             ▼
           Orgo          Da'at         Others
                           │
                           ▼
                        Kristal

Transversal Kor capabilities: Korio, email, offline,
QR/camera, notifications, relay and semantic exploration.
```


## One owner surface, several presentations

```text
Owner surface/object ref
World = W
           │
     ┌─────┼───────────┬─────────────┐
     ▼     ▼           ▼             ▼
 full web  Kor home   Kor detail   notification/deep link
  view     summary    projection      / Korio context
```

The presentations may differ in density. Owner identity, permissions and business meaning do not.

## One interaction, several projections

```text
IK id = 01ABC...
profile = orgo.task.offer.published/1.0.0
           │
     ┌─────┼──────────┬───────────┐
     ▼     ▼          ▼           ▼
 Android  Markdown   HTML      Constellation
 card      email     email       focus
```

## Human response

```text
Korio [Accept]
      │ explicit action
      ▼
Profile-specific envelope builder
      ▼
IK command orgo.task.offer.respond
      ▼
Orgo admission + transaction
      ▼
Receipt / assignment Event
      ▼
Korio projection update
```

## Offline

```text
Human action
   ▼
complete IK envelope
   ▼
Kor PendingInteraction
   │
   ├── Internet unavailable ──> optional Kor Relay transport
   │
   └── Internet available ────> IK target
                                  │
                                  ▼
                             Receipt/Event
                                  │
                                  ▼
                           owner reconciliation
```

## Email

```text
IK interaction
    ▼
Korio projection
    ▼
MIME: text/plain + text/markdown + HTML
     + interaction ref
     + optional portable IK record
    ▼
Human reply: ACCEPT
    ▼
email ingress parser
    ▼
new IK command with causation/correlation
```

## Relay does not become authority

```text
Phone A ── encrypted local transport ── Relay ── Phone B
  │                                        │
  └──────── canonical IK IDs unchanged ────┘

Relay receipt ≠ IK acceptance ≠ business completion
```

## Artifact/evidence path

```text
field capture
   ▼
local immutable bytes/digest
   ▼
owner storage / ArtifactRef
   ▼
IK interaction referencing artifact
   ▼
owner-domain intake
   └── if epistemic processing required → established Da'at/Kristal path
```


## Adaptive projection pipeline — 0.7 runtime

```text
Konnaxion / Orgo owner surface
  identity + World + permissions + revision
  navigation + attention/freshness/capability policy
  semantic blocks
                     │
                     ▼
             KOR PROJECTION RUNTIME
       ┌─────────────┼────────────────┐
       │             │                │
 stable navigation  attention      context resolver
                    classes/slots   network/device/a11y
       └─────────────┼────────────────┘
                     ▼
             adaptive composition
                     │
      ┌──────────────┼──────────────┐
      ▼              ▼              ▼
  minimal home   field/action    understand/review
                 blocks          blocks
      │              │              │
      └──────────────┴──────────────┘
                     ▼
             explicit owner action
                     ▼
              owner / IK boundary
```

Adaptation occurs only in the human/device projection. It does not change owner identity, permission, authority or business outcome.

## Cross-World critical attention — 0.7 runtime

```text
World A (current)             World B (authorized)
      │                              │
      │                    critical/interruptible item
      │                              │
      └──── minimal attention rail ◄─┘
                    │
                  [Open]
                    │
         switch context to World B
         revalidate auth + revision
                    │
                    ▼
              World B surface
```

No World B navigation/content is merged into World A.
