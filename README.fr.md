# Kor — 0.7.0

Kor est l’interface personnelle mobile de l’écosystème kOA : une **projection filtrée, simplifiée et orientée action de Konnaxion et Orgo**, adaptée à l’utilisateur, au World, aux permissions et au contexte.

> **Konnaxion et Orgo portent les environnements et états métier. Kor montre sur téléphone ce qui compte maintenant, sans créer une deuxième architecture métier.**

La navigation principale reste dérivée de la structure propriétaire du World. Les pages d’entrée restent minimales — contexte, annonce courte, une action dominante, quelques statistiques, quelques éléments utiles — tandis que les pages de détail peuvent utiliser le contrat adaptatif `kor.surface/1.2`.

## État exécutable 0.7

Le service accepte `kor.surface/1.0`, `1.1` et `1.2`. Le client Android implémente maintenant :

- navigation stable dérivée de Konnaxion/Orgo, Back hiérarchique, deep links et recherche dans « Plus »;
- classes d’attention A0–A7, slots d’accueil bornés, état vu/masqué/reporté lié à la révision et rail critique cross-World contrôlé par la politique propriétaire;
- fraîcheur/staleness explicite et blocage des actions sensibles lorsque la projection est périmée;
- renderer adaptatif pour `announcement`, `action`, `stats`, `list`, `checklist`, `form`, `capture`, `evidence`, `timeline`, `map`, `compare`, `discussion`, `media`, `relationship` et `status`;
- brouillons chiffrés et capture locale photo/audio/fichier/QR/localisation, digest SHA-256, téléversement, reprise, suppression et références d’artifacts dans les actions propriétaires;
- identité d’appareil Android Keystore, OIDC Authorization Code + PKCE, stockage chiffré et garde biométrique réelle;
- notifications FCM lorsqu’elles sont configurées, avec synchronisation périodique WorkManager comme voie de récupération;
- chrome Android français/anglais; le contenu projeté conserve sa locale, sa révision et sa provenance propriétaires.

Une action Kor ne devient jamais « réussie » parce que l’utilisateur a appuyé sur un bouton. Kor conserve les axes **capture locale → transport → admission → résultat propriétaire**. Le binding de déploiement approuvé reste responsable de construire et valider l’interaction canonique; les publishers Konnaxion/Orgo restent responsables de publier les surfaces autorisées.

## Structure produit

Kor ne possède pas les objets qu’il projette :

- **Konnaxion** reste propriétaire de ses Worlds, contenus et objets;
- **Orgo** reste propriétaire du travail opérationnel canonique;
- **IK** reste canonique pour les interactions transversales lorsqu’il s’applique;
- **Kor** possède la présentation mobile, l’orchestration d’attention, le cache/draft local, l’offline UX, la capture appareil, les notifications et les transports humains.

Korio, QR/caméra, email, relay, disponibilité, credentials et constellation sémantique sont des capacités contextuelles, pas une taxonomie de navigation imposée.

## Démarrage

Sous Windows, lancer `START_KOALI.cmd` depuis Koali Spaces et ouvrir **Écosystème**. Le [manifeste Kor](koali.integration.json) lance le service et son worker avec le binding Orgo épinglé. Par défaut, Kor écoute sur `8305` et l’API Orgo sur `21115`.

```powershell
Invoke-RestMethod http://127.0.0.1:8305/health/ready
Invoke-RestMethod http://127.0.0.1:8305/health/orgo
```

La première sonde vérifie la disponibilité du service. La deuxième contrôle la session et l’organisation Orgo configurées. Adapter les ports si le profil les surcharge. Le [guide de développement](docs/33_DEVELOPMENT_AND_CI.md) donne aussi la procédure autonome sous Windows.

Pour un service autonome dans un shell POSIX, utiliser les commandes suivantes.

```bash
python3.14 -m venv .venv
. .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -e ".[test]"
kor init-local
. var/local/env.sh
kor serve
```

Consulter l’[index de la documentation](docs/00_INDEX.md), l’[état de l’implémentation](IMPLEMENTATION.fr.md) et la [validation locale du 30 décembre](VALIDATION.md#validation-locale-du-30-décembre-2026).
