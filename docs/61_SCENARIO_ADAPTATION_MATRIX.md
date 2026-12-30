# Scenario Adaptation Matrix — Kor 0.7 Design Input

**Status:** design/acceptance mapping derived from the supplied scenario corpora. Kor 0.7 implements the generic mobile primitives described here; scenario-level success still depends on authorized owner publishers/bindings and deployment validation.

## Purpose

Kor must remain one coherent mobile product across very different situations. The scenario mosaics show that the correct response is **not** to add a top-level app module for every scenario. Instead Kor needs a stable information architecture plus a small set of adaptive surface primitives.

This matrix maps recurring scenario families to the mobile presentation/capabilities Kor should provide.

## 120-scenario mosaic — eight experience bands

The supplied 120-scenario set naturally stresses eight broad experience bands in groups of 15. The labels below are Kor design labels, not new owner-domain taxonomies.

| Scenarios | Experience band | Typical need | Kor composition emphasis | Device/offline needs |
|---|---|---|---|---|
| 001–015 | Find & Understand | move from signal/question to structured understanding | announcement, evidence, timeline, compare, relationship, source links | search/cache, provenance, optional media |
| 016–030 | Learn & Share | capture situated knowledge and carry learning through activity | media, checklist/progress, capture, evidence, discussion | audio/photo/file capture, offline media/transcript |
| 031–045 | Collaborate & Create | connect needs, design, versions, experts and next steps | form, discussion, compare, timeline/version, list | drafts, attachments, resumable work |
| 046–060 | Choose & Govern | compare options, criteria, evidence, legitimacy and decisions | compare, evidence, discussion, status, provenance, decision timeline | accessible comparison, secure acknowledgement/actions |
| 061–075 | Organize & Act | give responsible people context, tracked work and evidence | action, checklist, capture, status, map, evidence | camera/QR/location, offline queue, field readability |
| 076–090 | Respond & Coordinate | qualify signals, act quickly, maintain shared reality, survive disconnection | critical announcement, action, timeline, map, status, assignments | push, offline/relay, freshness, permission-safe location |
| 091–105 | Remember & Improve | connect results, decisions, causes and recurrence | timeline, compare/diff, evidence, relationship, outcome links | durable cache, provenance, revision/change indicators |
| 106–120 | Disseminate & Public | explain/publish knowledge while preserving context and source versions | media, announcement, source/provenance, language/version, discussion where enabled | multilingual rendering, low-bandwidth fallback, supersession |

### Design conclusion

The same Kor shell can cover all eight bands if:

- landing/navigation stays stable;
- detail surfaces can compose appropriate blocks;
- owner meaning is preserved;
- device capability and freshness are explicit;
- Kor can hand off to richer Konnaxion/Orgo views when mobile detail is not sufficient.

## 36 canonical scenarios — problem families

The 36 canonical scenarios stress eight systemic problem families. Kor is not expected to solve these system-wide problems alone; it is the human/device boundary that must preserve the required context and action path.

| Canonical problem family | Count | Kor responsibility |
|---|---:|---|
| coordination breakdown | 5 | current shared state, assigned action, handoff context, escalation visibility, freshness |
| knowledge attrition | 5 | capture, provenance, structured method/media, versioned continuity |
| evidence vs noise | 5 | evidence/source blocks, verification state, uncertainty, compare, provenance |
| action-learning loops | 5 | action → evidence → owner outcome → review timeline/lessons |
| capacity / sovereignty | 5 | offline/local operation, exportable evidence/context, no hidden dependency on one provider |
| distributed intelligence | 4 | contributions, expertise/context links, local capture, explainable routing |
| decision traceability | 4 | criteria/options/evidence, decision record, causation/history links |
| signal/context loss | 3 | preserve source, context, revision and meaning across transport/handoffs |

## Urgency stress

The canonical scenarios include routine, moderate, high, critical and immediate situations. This makes several Kor rules non-optional:

- required/critical attention cannot be treated like dismissible recommendation content;
- stale operational data must look stale;
- cross-World interruptive attention is needed for explicitly eligible critical situations;
- push failure must recover through pull/manual/local paths;
- offline action must never be rendered as owner success;
- safety-critical content needs a safe fallback when an adaptive renderer/capability is unavailable.

## Capability coverage by situation

### Investigation / evidence-heavy work

Needed:

- source/provenance view;
- version/change markers;
- evidence block;
- compare block;
- bounded relationship/constellation view;
- full-owner-detail handoff.

Kor should summarize first and allow deep exploration; it should not attempt to reproduce a full knowledge workstation on a phone.

### Learning / knowledge capture

Needed:

- media + transcript;
- structured method/checklist;
- photo/audio/file capture;
- drafts;
- versioned source references;
- progress/continuation.

### Collective design / governance

Needed:

- options/criteria comparison;
- contribution/discussion;
- disagreement/uncertainty visibility;
- decision/provenance timeline;
- accessible long-form detail.

Kor can be the participation/decision companion while Konnaxion may still provide richer analysis/editing when necessary.

### Field execution

Needed:

- one dominant next action;
- concise instructions;
- checklist;
- QR/camera/file/location capture;
- evidence queue;
- strong offline status;
- large touch targets / outdoor readability.

This is one of Kor's strongest natural fits.

### Emergency coordination

Needed:

- explicit safety/critical interruption class;
- cross-World attention rail where policy permits;
- current revision/freshness;
- timeline/map/current assignments;
- offline/local relay;
- degraded dependency status;
- no hidden “dismiss required” behavior.

Kor is a valuable operational edge, but it cannot be the sole source of authoritative incident truth unless the owner architecture explicitly makes it so.

### Review / institutional memory

Needed:

- immutable/traceable event ordering;
- compare/diff across revisions/incidents;
- evidence and owner outcome links;
- explanation of what was known at the time;
- no hindsight rewriting of historical state.

### Public dissemination

Needed:

- localized/media-rich presentation;
- low-bandwidth fallback;
- source/provenance and uncertainty state;
- version/supersession propagation;
- explicit stale translation state.

## Current Kor 0.7 fit

Kor 0.7 implements the scenario-adaptive shell described by this matrix:

- owner-derived Worlds/navigation and minimal landing grammar;
- adaptive semantic blocks for understand/learn/create/choose/act/coordinate/review/publish detail surfaces;
- revision/freshness/translation state;
- A0–A7 attention policy, bounded home slots and cross-World critical attention;
- encrypted local drafts and photo/audio/file/QR/location capture;
- artifact upload/retry/delete before owner-action submission;
- OIDC/PKCE, Keystore device identity, biometrics, FCM wake-up and periodic recovery sync;
- FR/EN app chrome with owner content locale kept independent.

Scenario support still depends on the owner system publishing the relevant authorized surface content/actions. Kor does not synthesize a map, evidence set, decision rule, assignment or emergency obligation that Konnaxion/Orgo did not supply. Deployment-specific owner publishers/bindings and real field/platform validation therefore remain integration/release responsibilities, not missing Kor presentation primitives.

## Acceptance principle

A scenario is not “supported” merely because Kor can display its title and a button.

For scenario coverage, Kor must demonstrate that it can:

1. preserve the correct owner context and permissions;
2. present the information form needed for the human decision/action;
3. capture the required input/evidence with honest local/offline states;
4. preserve freshness/version/provenance where the scenario depends on them;
5. execute or queue consequential actions through the correct owner/IK boundary;
6. recover safely from capability/network failure;
7. remain accessible and understandable in the target field conditions.

## Reference test archetypes

The implementation test suite should eventually include at least one end-to-end archetype from each experience band and at least one **critical/offline** combination. Recommended stress set:

- urgent multi-agency/incident coordination;
- vulnerable-person field visit with offline checklist/evidence;
- evidence comparison with a changed source revision;
- multilingual urgent instruction updated while offline;
- collective option comparison + contribution;
- situated knowledge capture using audio/photo;
- after-action reconstruction from a timeline;
- public publication superseded after its source changes.

These archetypes test composition capability rather than hard-coding scenario-specific product modules.
