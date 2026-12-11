# EventHub API

Une api rest dev avec spring boot pour la gestion d'événements.

## architecture
- **On utilise 4 couches** : `Controller` `Service` `Repository` `Model`
- **Sécu des données avec le DTO** : Utilisation de `record` (`EvenementDTO`) pour pas exposer les entités JPA.
- **normes REST** : On versionne les endpoints (`/api/v1/evenements`) et on gère les codes HTTP via `ResponseEntity` (`200`, `201`, `404`).
- **performance & transactions** : `@Transactional(readOnly = true)` par défaut sur les lesctures comme findbyid(), surchargé avec `@Transactional` sans rien devant pour les écritures.

## Pour lancer le projet
1. Démarrer l'appli dans le fichier `GestionnaireEvenementsApplication`.
2. Utiliser l'index ou l'interface swagger pour les tests : `http://localhost:8080/index.html` / `http://localhost:8080/swagger-ui/index.html`
 

IMPORTANTTTTTTTTT !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

# Vérif EventHub

**Projet :** EventHub (gestionnaire d'événements, Spring Boot)
**Date :** 10/12/2026
**Périmètre :** cohérence des noms, erreurs de compilation, séparation des responsabilités


┌─────────┬────────────────────────────────────────────────────┬────────────────────────────────────────┐
│ Méthode │                        URL                         │                  Rôle                  │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/evenements                                 │ Liste des événements                   │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/evenements/{id}                            │ Un événement                           │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ POST    │ /api/v1/evenements                                 │ Créer un événement                     │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ PUT     │ /api/v1/evenements/{id}                            │ Modifier un événement                  │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ DELETE  │ /api/v1/evenements/{id}                            │ Supprimer un événement                 │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/evenement/{evenementId}/commentaire        │ Commentaires d'un événement            │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ POST    │ /api/v1/evenement/{evenementId}/commentaire        │ Ajouter un commentaire                 │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ PUT     │ /api/v1/commentaire/{id}                           │ Modifier un commentaire                │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ DELETE  │ /api/v1/commentaire/{id}                           │ Supprimer un commentaire               │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/utilisateurs                               │ Liste des utilisateurs                 │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ POST    │ /api/v1/utilisateurs                               │ Créer un utilisateur                   │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ POST    │ /api/v1/utilisateurs/{id}/evenements/{evenementId} │ Inscrire un utilisateur à un événement │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ DELETE  │ /api/v1/utilisateurs/{id}/evenements/{evenementId} │ Désinscrire un utilisateur             │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/utilisateurs/{id}/evenements               │ Événements d'un utilisateur            │
├─────────┼────────────────────────────────────────────────────┼────────────────────────────────────────┤
│ GET     │ /api/v1/evenements/{evenementId}/participants      │ Participants d'un événement            │
└─────────┴────────────────────────────────────────────────────┴────────────────────────────────────────┘