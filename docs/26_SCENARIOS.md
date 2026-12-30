# Canonical Usage Scenarios

**Status:** product acceptance scenarios. These are target behavior, not proof of deployment.

The supplied Koali scenario mosaics establish recurring patterns: understand signals, learn/share situated knowledge, collaborate/create, choose/govern, organize/act, respond/coordinate, remember/improve and disseminate publicly — while preserving provenance, working offline where necessary and reconnecting action to evidence.

The detailed Kor 0.7 mapping is in [`61_SCENARIO_ADAPTATION_MATRIX.md`](61_SCENARIO_ADAPTATION_MATRIX.md). The key conclusion is that Kor needs **one stable shell plus adaptive surface composition**, not one fixed card grammar and not a new top-level module for every scenario family.

Across all scenarios, Kor is the mobile projection of authorized Konnaxion/Orgo context. Korio is one human communication projection inside that experience. Consequential cross-system actions are IK interactions admitted under a Profile and routed to the owning domain; transport delivery or local rendering is never itself the business commit.

## SC-UX-001 — Same World, simplified phone surface

**Situation:** a participant can access a Konnaxion World with Home, Projects, Consultations, Team and Documents.  
**Flow:** Kor selects the same World, projects the highest-value phone destinations, renders Home as one short announcement + one dominant action + three stats, and exposes the remaining authorized destinations through More.  
**Acceptance:** every destination/object deep-links to the same owner reference; Kor does not create a parallel `Explore / Work / Nearby / Me` taxonomy or broaden permissions.

## SC-UX-002 — Orgo work projected without becoming Kor work state

**Situation:** a worker has Orgo tasks inside a Case.  
**Flow:** Kor shows “My work”, a next-action button, concise counts and a short due list; opening an item reveals the owner Task/Case detail and permitted actions.  
**Acceptance:** task/assignment state remains Orgo-owned; queued/offline actions are not shown as committed before owner confirmation.

## SC-MOB-001 — Hardware-store retrieval during an incident

**Situation:** a field team needs a part immediately.  
**Flow:** Orgo Task → candidate qualification → 3-minute offer → accept → scoped purchasing/pickup mandate → optional location session → store scan/redeem → transport → handoff evidence → Task completion.  
**Acceptance:** store verifier sees only issuer, allowed resource/limit, validity and holder proof; not the full incident Case.

## SC-MOB-002 — Routine equipment pickup

Same primitives, no emergency. A technician accepts tomorrow's pickup, presents a paper QR, custodian scans it, and the Task records release and later installation. Demonstrates that mandate/dispatch are general coordination features.

## SC-MOB-003 — Offline wildfire field work

A team synchronizes tasks/maps/instructions, loses all connectivity, records observations/evidence and performs offline mandate checks. On reconnection, the queued IK interactions are submitted with their original stable identity/idempotency semantics and conflicts are resolved by the owner without “latest device wins.”

## SC-MOB-004 — Volunteer availability

A person marks themselves available for logistics for two hours and chooses push + voice call only for critical offers. Availability expires automatically. No permanent tracking starts.

## SC-MOB-005 — Sensitive transport assignment

A transport Task includes capability and safeguarding gates. A driving credential alone is insufficient because policy requires additional contextual gates and human approval. EkoH signals remain scoped; the final eligibility decision is explainable.

## SC-MOB-006 — Expired offer race

Two qualified candidates receive an offer. Candidate A accepts first and Orgo assignment commits. Candidate B taps accept seconds later and receives “no longer available.” B is never shown as assigned.

## SC-MOB-007 — Offline acceptance intent

For a low-risk policy that permits it, the user records an acceptance intent while disconnected. UI says “queued — assignment not confirmed.” The server may reject it if expired/claimed before reconnect.

## SC-MOB-008 — QR copied from a screenshot

A single-use online mandate is copied. First authorized redeem succeeds. Second scan reports already redeemed. No Task state is altered by the rejected replay.

## SC-MOB-009 — Paper QR without internet

A verifier scans a paper mandate offline. Signature and expiry pass using cached trust material. UI says “signature valid — online status not confirmed” because revocation/redeem freshness cannot be guaranteed.

## SC-MOB-010 — Location sharing denied

User accepts a task but declines location permission. If location is optional, execution continues with manual checkpoints. If precise live location is a mandatory disclosed gate, the app explains that the user cannot enter that execution mode and offers coordinator contact/reassignment.

## SC-MOB-011 — Email received while disconnected

User shares an `.eml` file into Kor with no network. App stores an encrypted EmailArtifact/local import record. On reconnect it is normalized and submitted to Orgo Intake; only then does the UI show the accepted Signal reference.

## SC-MOB-012 — Semantic instructions

Server generates concise French instructions plus semantic crystals. The app stores both. Offline, rendered text remains fully usable. If the semantic runtime is unavailable, no critical function is lost.

## SC-MOB-013 — Notification permission denied

User declines Android notifications. App still works. The availability/settings screen warns that push offers will not alert them and lets them choose email/voice alternatives if configured.

## SC-MOB-014 — Lost device

Coordinator revokes a device. New mandates and online actions from it fail. Existing offline exposure is bounded by device lock, app encryption and expiration; product does not promise instant remote erasure while offline.

## SC-MOB-015 — Assignment changes during offline execution

A Task is reassigned on server while the original worker is offline. Their later status mutation conflicts. App shows the current assignment/state and blocks silent last-write-wins.

## SC-MOB-016 — Multilingual urgent instruction update

An instruction changes while translations already exist. Server returns a new semantic/rendering version and identifies stale variants. App shows freshness and never silently treats an outdated offline translation as current.

## SC-KOR-017 — Museum archaeology Korio

A museum starts an archaeology project and sends an invitation Korio. A participant receives it online, joins the project and later visits a field site. They contribute a photo and observation. The contribution is retained as an observation even if no archaeology credential is present. A validated archaeology credential plus relevant EkoH context makes another participant eligible for a review role; they receive a role-proposal Korio and the authorized contextual information needed for review.

## SC-KOR-018 — Archaeology project on a phone hotspot

The field site has no Internet. One participant starts a Kor Relay using Local Only Hotspot. Other Kor users join by QR/system Wi-Fi. They exchange project Korios and submit observations. The host has no extra review authority. A participant can exercise a bounded cached delegation only when the applicable IK Profile/domain policy permits that offline authority; otherwise the role response remains pending/provisional until an owner can admit and commit it.

## SC-KOR-019 — Hardware-store scan becomes execution evidence

A participant accepts a Korio Task Offer to pick up a part. The Task Bundle contains item/substitution rules and a scoped purchase/pickup mandate. At checkout the store scans the mandate. Online verification/exercise succeeds under the applicable owner/IK contract and emits the corresponding receipt/evidence reference. The coordinator sees that the pickup checkpoint happened without receiving unrelated personal or Case data.

## SC-KOR-020 — Relay host is malicious

A malicious host creates a hotspot named like a legitimate Kor session. Participants who scan the legitimate join QR detect a fingerprint mismatch and refuse the session. If a legitimate relay host modifies a signed/digested Korio projection or portable canonical IK package, integrity verification fails. Hosting never grants assignment authority.

## SC-KOR-021 — Credential filter without discarding public input

A public project asks anyone nearby to report a possible artifact location. All observations are accepted as unreviewed contributions. Only credential-validated reviewers receive the review role. The system does not delete or de-rank observations merely because their contributors lack credentials; it labels provenance and verification state.


## Kor 0.7 adaptive-design acceptance scenarios

These scenarios are design targets and are **not** claims of current 0.6 runtime implementation.

### SC-ADAPT-022 — Required item cannot be hidden

**Situation:** an owner surface declares a required safety action and forbids dismissal.  
**Flow:** the user opens the attention menu and attempts to hide it. Kor offers only the permitted acknowledgement/action/escalation or an owner-allowed snooze; the destination remains visible.  
**Acceptance:** local UX state cannot suppress a non-dismissible required/critical owner revision.

### SC-ADAPT-023 — Same surface changes revision

**Situation:** a long-lived project surface remains `surface_id=P1`, but the owner changes instructions from revision 41 to 42.  
**Flow:** Kor had previously marked revision 41 seen. Revision 42 syncs.  
**Acceptance:** Kor presents “Updated since your last visit” even though `created_at` and `surface_id` are old; any dismissal tied to revision 41 does not hide revision 42.

### SC-ADAPT-024 — Critical attention in another World

**Situation:** the user is browsing a personal/community World while an authorized emergency World publishes an interruptive required action.  
**Flow:** Kor shows a privacy-minimal global attention rail. Tap switches to the emergency World, revalidates authorization/revision and opens the target surface.  
**Acceptance:** no unrelated emergency-World detail leaks before context switch; primary navigation of the current World is not reordered.

### SC-ADAPT-025 — Field action with capability fallback

**Situation:** an inspection requests photo evidence as preferred, text observation as allowed fallback. Camera permission is denied.  
**Flow:** Kor explains the photo option is unavailable and offers structured text capture.  
**Acceptance:** the task remains actionable under owner policy and Kor does not fabricate a photo/evidence receipt.

### SC-ADAPT-026 — Required capture capability unavailable

**Situation:** a mandate verification path explicitly requires QR scanning and has no alternative.  
**Flow:** the device has no usable camera/scan capability.  
**Acceptance:** Kor fails closed for that path, explains the requirement and exposes the owner-provided alternate contact/device route if any.

### SC-ADAPT-027 — Operational surface becomes stale offline

**Situation:** wildfire instructions are cached. The owner freshness window expires while the device remains offline.  
**Flow:** the instructions stay readable for context, but Kor marks them stale/expired according to policy and blocks actions that require current state.  
**Acceptance:** cached availability is never presented as proof of current validity.

### SC-ADAPT-028 — Compare before collective choice

**Situation:** a consultation exposes three options, criteria, evidence and disagreements.  
**Flow:** Kor renders a `compare` block with an accessible vertical equivalent and links to provenance; contribution/action remains owner-governed.  
**Acceptance:** Kor does not invent a winning option or hide unknown/non-comparable criteria.

### SC-ADAPT-029 — Knowledge capture with audio/photo

**Situation:** a retiring expert demonstrates a method in the field.  
**Flow:** Kor presents a capture surface with structured notes, audio and photo as allowed capabilities; drafts persist offline.  
**Acceptance:** each captured artifact retains local status/provenance and only becomes owner-attached after upload/admission.

### SC-ADAPT-030 — Source changes after publication

**Situation:** a source document changes and dependent public media may now be misleading.  
**Flow:** owner revision propagates; Kor marks affected publication surfaces changed/stale and exposes source/version links.  
**Acceptance:** the previous version is not silently presented as current and translated variants can independently show stale status.
