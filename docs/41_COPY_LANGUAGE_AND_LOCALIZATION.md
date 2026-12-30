# Copy, Language and Localization

## Languages

Kor should be internationalizable from first implementation. Initial product languages can be selected by release plan; architecture must support at least English and French without structural changes. **All app chrome must use locale resources; hard-coded production UI strings are non-conformant.**

## Canonical terms

Do not translate product names:

- Kor
- Korio / Korios
- Koali
- Orgo
- EkoH
- Kristal
- SemantiK Architect
- Interaction Kernel / IK

Domain terms may be localized.

## French examples

- “Nouveau Korio du Musée X.”
- “Répondre avant 14 h 05.”
- “Tâche confirmée par Orgo.”
- “Enregistré sur ce téléphone — pas encore synchronisé.”
- “Mandat valide hors ligne — la révocation actuelle n’a pas pu être vérifiée.”
- “Démarrer un réseau Kor local.”

## English examples

- “New Korio from Museum X.”
- “Respond by 2:05 PM.”
- “Assignment confirmed by Orgo.”
- “Saved on this phone — not yet synchronized.”
- “Mandate valid offline — current revocation status could not be checked.”
- “Start a local Kor network.”

## Do not collapse distinct concepts

Never use the same localized word for:

- delivered vs accepted;
- task acceptance deadline vs task due time;
- identity verified vs mandate valid;
- credential validated vs person trusted;
- local relay receipt vs IK acceptance vs owner-domain confirmation;
- offline signature valid vs online status current.

## Reading level

Primary instructions should be short and concrete. Advanced cryptographic/audit detail belongs under expandable detail without hiding important limitations.

## Semantic rendering

When text is generated/rendered by SemantiK Architect, Kor must retain:

- content language;
- source semantic/version reference;
- render version;
- timestamp;
- whether text is authoritative instruction, summary or explanatory rendering.

A translation must not silently change deadlines, numbers, legal scope or mandate terms.


## Email and low-bandwidth copy

Markdown Korios use natural prose first. Structured labels appear only when they remove ambiguity around action, timing, authority, quantity, safety or response options.

Preferred email action copy:

- “Open this Korio in Kor” / « Ouvrir ce Korio dans Kor »;
- “Reply before …” / « Répondre avant … »;
- “Complete before …” / « À accomplir avant … »;
- “Delivery reported by mail system” rather than “Read” for DSN;
- “Displayed by mail client” rather than “Read” for MDN `displayed`.

Qualify “accepted” precisely: human choice accepted, IK interaction accepted/admitted, and owner-domain effect confirmed are distinct states. Never use bare “accepted” where the distinction changes the user’s understanding.


## Adaptive attention and freshness copy — 0.7 runtime

Attention reason copy SHOULD use a small stable vocabulary:

- Action required / Action requise
- Safety update / Mise à jour de sécurité
- Due today / À faire aujourd'hui
- Overdue / En retard
- Waiting for you / En attente de vous
- Continue where you left off / Continuer où vous étiez
- Updated since your last visit / Mis à jour depuis votre dernière visite
- Pinned by you / Épinglé par vous

Dismissal verbs must reflect semantics:

- **Dismiss/Hide** only for optional presentation;
- **Snooze until…** only when deferral is allowed;
- **Acknowledge** only when it is an explicit owner/domain action.

Freshness copy SHOULD name time/source state rather than vague colors:

- “Last synchronized 2 min ago.”
- “Stale — last update at 14:37.”
- “Expired — reconnect before executing this action.”
- “Translation is older than the source version.”

Never say “up to date” unless the applicable owner freshness policy supports that claim.
