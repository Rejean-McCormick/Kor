# Validation — Kor 0.7.0

## Validation locale du 30 décembre 2026

| Contrôle | Résultat et périmètre |
|---|---|
| Suite propriétaire Kor | **80/80** sur le checkout local. Depuis Kor, la suite se lance avec `python -m pytest -q tests` dans le venv Python 3.14. |
| Sonde du profil Koali isolé | **HTTP 200** sur `/health/orgo` après réassociation. La sonde vérifie la session et l’organisation de l’API Orgo configurée, sur le port `21115` lors de cette exécution. |
| Transaction propriétaire Kor–Orgo | **PASS** sur une instance PGlite jetable. Orgo a enregistré un seul commentaire et renvoyé un reçu `succeeded`. Le rejeu identique a été dédupliqué et le rejeu divergent refusé. |
| Diagnostic indépendant | **21/21** pour la suite KorDiag. **105/105** pour la campagne écosystème LevelUpDiag-Koali, exécution `20261230T202437Z-ebeead76`. |

Les références locales sont `Bilan-kOA-2026-12-30.md` à la racine du workspace et le `summary.json` de cette exécution LevelUpDiag sous le dossier `.levelupdiag/runs/` de Koali Spaces. Pour rejouer la transaction, consulter `validation/kor-orgo-konvergence/README.md` dans Orgo et préparer une instance et des données de test jetables. Le scénario écrit dans Orgo.

Le profil local avait le push appareil indisponible. La validation sur téléphone physique, la distribution Play et la revue de confidentialité et de sécurité restent des étapes de [qualification de publication](docs/49_RELEASE_REQUIREMENTS.md).

## Preuve historique de la livraison 0.7

> Runtime update (2026-10-03): Kor now targets Python `>=3.14,<3.15`. This historical evidence predates that migration. Run the full suite after installing the project with `python -m pip install -e ".[test]"`.

La priorité de cette livraison est la complétude du code 0.7; cette section ne prétend pas fournir une qualification de production exhaustive.

| Vérification | Résultat actuel |
|---|---|
| Tests service/contrats/sécurité/adaptive exécutables dans cet hôte | **48 passed** |
| Suite incluant `test_protocols.py` | **preuve historique non exécutée ici** : le module hôte `cbor2` était absent lors de cette capture; `cbor2==6.1.4` est désormais installé via `pyproject.toml` dans l’environnement Python 3.14 du projet |
| Meta-validation contrats | **22 schémas** |
| Payload/Profile proposal checks | **14 propositions : positif/empty/unknown/required PASS** |
| Markdown links | **289 liens locaux valides** après régénération documentaire |
| Python compileall | **PASS** |
| `kor.surface/1.2` | **schéma + service + fixture/tests + parser/renderer Android présents** |
| Android build/lint | **non exécuté sur cet hôte** : `gradle-wrapper.jar` et SDK Android absents |
| Canonical owner/IK conformance | **dépendance de déploiement non fournie** |
| Real-device/Play/privacy/security release evidence | **hors de cette génération de code; release gate reste fermé** |

Le runtime 0.7 code les invariants critiques suivants : séparation transport/admission/outcome, révision/fraîcheur propriétaire, refus des actions sensibles sur contexte périmé, classes d’attention lexicographiques, suppression/report contrôlés, rail cross-World policy-gated, drafts/captures chiffrés et upload d’artefacts avant action propriétaire.

Les fichiers historiques sous `evidence/` sont conservés pour traçabilité; ils ne deviennent pas automatiquement une preuve du code Android actuel.
