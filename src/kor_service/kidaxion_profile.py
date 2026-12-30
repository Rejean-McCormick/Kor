"""Projection jeunesse pour une surface Kor déjà autorisée par son propriétaire.

Le profil est présentationnel : aucune nouvelle navigation canonique, aucun
jeton QR, aucune permission ni tâche n'est créé par ce module. C'est la couche
propriétaire Konnaxion/Orgo qui doit authentifier et filtrer AVANT cet appel.
"""
from __future__ import annotations


def project_kidaxion(surface: dict, *, expected_subject_ref: str, owner_authorized: bool) -> dict:
    if owner_authorized is not True:
        raise ValueError('Une admission explicite du propriétaire est requise')
    if not isinstance(surface,dict) or surface.get('surface_specversion')!='kor.surface/1.2':
        raise ValueError('Surface Kor 1.2 requise')
    audience=surface.get('audience')
    if not isinstance(audience,dict) or audience.get('subject_ref')!=expected_subject_ref:
        raise ValueError('Audience non concordante')
    owner=surface.get('owner',{})
    if not isinstance(owner,dict) or owner.get('system') not in ('orgo','konnaxion'):
        raise ValueError('Propriétaire canonique absent')
    presentation=surface.get('presentation') or {}
    navigation=surface.get('navigation') or {}
    world=surface.get('world') or {}
    for label in (navigation.get('label'),presentation.get('title'),world.get('title')):
        if not isinstance(label,str) or len(label)>200:
            raise ValueError('Texte de surface invalide')
    # Aucune action, statistique, QR, fragment, message privé, aide ou score
    # n'est déduit de la projection. Des actions server-authored seront exposées
    # séparément une fois la session scolaire admise.
    return {
       'format':'kor.kidaxion-visual/1',
       'owner_system':owner['system'],
       'owner_surface_ref':owner.get('surface_ref'),
       'world_ref':world.get('world_ref'),
       'world_title':world['title'],
       'title':presentation['title'],
       'section':navigation['label'],
       'owner_action_refs':[],
       'dispatch_allowed':False,
       'runtime_outcome':None,
    }
