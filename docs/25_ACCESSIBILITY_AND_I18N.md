# Accessibility, Language and Field Usability

**Status:** target specification.

## Accessibility baseline

The Android application MUST be usable with:

- TalkBack;
- large font/display scaling;
- switch/keyboard navigation where Android supports it;
- high-contrast/light/dark system settings;
- reduced dexterity / one-handed operation;
- color vision differences.

Do not communicate mandate validity, urgency or sync state through color alone.

## Field design

- minimum comfortable touch targets;
- short action labels with status confirmation;
- high contrast outdoors;
- avoid dense dashboards during active execution;
- keep critical instructions accessible offline;
- show timestamps and freshness;
- use haptic/audio cues only as supplements;
- prevent accidental completion/redeem with appropriate confirmation, but do not add excessive friction to routine actions.

## Language

All user-facing app-chrome strings are localized resources, not hard-coded. Initial target locales SHOULD include `fr-CA` and `en` because current source material is bilingual, but actual launch locales are a product decision. Hard-coded French/English production strings in Compose/Kotlin are a release defect.

Task content has its own language/version metadata independent of app chrome language.

## SemantiK Architect and translation

Server-side semantic rendering may produce localized task presentations. Critical content must identify its approved/source version. A translation generated later must not silently replace an approved offline instruction without version/freshness indication.

## Adaptive block accessibility — 0.7 runtime

Every semantic block kind has an equivalent that preserves meaning and action:

- map → location/list representation;
- relationship/constellation → structured list/tree;
- audio/video → transcript/captions for essential content;
- comparison table → criterion-grouped vertical representation at large text;
- drag/reorder → explicit move/action controls;
- timeline → ordered semantic list with timestamps/source labels;
- capture → labelled permission/capability state and non-gesture-only controls.

An unsupported accessibility path for a critical block is not an acceptable “visual-only” release.

## Translation freshness — 0.7 runtime

Owner content locale is independent from app chrome locale. Versioned translated content SHOULD expose source revision and translation revision/status. If source revision advances first, Kor must show that the translation is stale and follow owner policy; it must not silently present the previous translation as current.

## Emergency/urgent comprehension

Use plain language:

```text
Accept by 14:05
Complete by 14:40
Location sharing OFF
Mandate valid until 15:10
Saved on this phone — not yet synchronized
```

Avoid ambiguous icons without labels.

## QR accessibility

Mandate screen includes human-readable content and reference, not QR alone. Paper print format should include sufficient contrast/quiet zone and a text fallback/reference for damaged codes.
