# Kor 0.7.0 — code et état d’implémentation

Cette livraison transforme la conception adaptative 0.7 en runtime exécutable. Kor reste une **projection mobile filtrée de Konnaxion/Orgo** : il possède l’expérience téléphone, le cache/offline, l’orchestration d’attention, les brouillons/captures et les transports humains; il ne devient pas propriétaire des objets ou résultats métier qu’il projette.

## Démarrage service

Python 3.14 :

```bash
python3.14 -m venv .venv
. .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -e ".[test]"
kor init-local
. var/local/env.sh
kor serve
```

Dans un second terminal :

```bash
. var/local/env.sh
kor worker
```

Le mode local est un environnement de développement. Sans binding propriétaire/IK approuvé, les actions qui exigent cette autorité échouent explicitement; aucun `202`, upload ou transport local ne signifie résultat métier réussi.

## Runtime 0.7 livré

| Capacité | Implémentation |
|---|---|
| Projection mobile | `kor.surface/1.0`, `1.1`, `1.2`; Worlds/navigation propriétaires, hiérarchie, deep links internes, `Plus` recherchable/épinglable |
| Attention | classes A0–A7 lexicographiques, slots bornés, déduplication, raisons explicables, seen/dismiss/snooze liés à la révision, rail critique cross-World |
| Fraîcheur | `revision`, `updated_at`, `observed_at`, `stale_after`, `expires_at`, politique informational/operational/safety-sensitive; actions sensibles bloquées lorsque nécessaire |
| Blocs adaptatifs | `announcement`, `action`, `stats`, `list`, `checklist`, `form`, `capture`, `evidence`, `timeline`, `map`, `compare`, `discussion`, `media`, `relationship`, `status` |
| Formulaires | brouillons chiffrés, validation locale, choix simples/multiples, numérique, date/heure, acknowledgement, visibilité conditionnelle, soumission propriétaire explicite |
| Capture terrain | photo, audio, fichier, QR et localisation foreground; chiffrement local, SHA-256, limite de taille, retry/suppression et upload avant référence dans l’action |
| Appareil | Android Keystore, identité P-256, garde biométrique, permissions à la demande, détection de capacités |
| Auth | OIDC Authorization Code + PKCE en production; jeton manuel uniquement en debug |
| Notifications | FCM HTTP v1/service Android lorsque configuré; notification = navigation/attention, jamais vérité métier |
| Sync | cache Room chiffré, WorkManager, tombstones, file offline d’actions, distinction local/transport/admission/outcome |
| Connectivité | état online/limité/offline visible; le cache reste lisible sans prétendre être frais ou confirmé |
| i18n/accessibilité | chrome FR/EN, contenu propriétaire séparé de la locale app, traduction source/révision explicite, alternatives liste pour map/relations et transcript média |
| Service | FastAPI, isolation tenant/sujet, stockage chiffré, révisions optimistes, quotas/limites, API surfaces/actions/artifacts/push/devices/relay/location/email/semantic |

## Intégrations externes requises

Le repo fournit les ports et comportements fail-closed, mais ne peut pas fabriquer les systèmes propriétaires absents :

- publishers Konnaxion/Orgo produisant les surfaces autorisées;
- binding de déploiement qui construit/valide les interactions canoniques et retourne admission/résultat propriétaire;
- configuration OIDC réelle, credentials FCM et clés/contrats de production;
- vérificateurs de mandats/credentials propres au domaine;
- politique de release Play, privacy/Data Safety, observabilité et revue sécurité.

Ces dépendances ne sont pas des stubs d’interface utilisateur : lorsqu’elles manquent, les chemins correspondants échouent explicitement plutôt que d’inventer une réussite.

## Android

Ouvrir `android/` avec JDK 17 et SDK 36. Le snapshot contient les sources Gradle mais pas le `gradle-wrapper.jar`; Android Studio/une installation Gradle peut régénérer le wrapper puis exécuter :

```bash
cd android
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

La variante release exige HTTPS et OIDC configuré. Le HTTP/jeton manuel est réservé au debug.

## Contrôles

```bash
make check
make release-check
```

`make check` vérifie le runtime disponible. `make release-check` reste volontairement plus strict : il couvre des obligations de déploiement, de propriétaires externes et de publication qui ne doivent pas être simulées dans Kor.
