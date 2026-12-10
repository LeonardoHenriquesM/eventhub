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

---

## 1. Cohérence des noms

| Fichier | Problème | Correction minimale |
|---|---|---|
| `model/Evenement.java`, `dto/EvenementDTO.java` | Le champ s'appelle `status` (anglais) alors que l'enum est `Statut` (français) et que tout le reste du projet est en français (`titre`, `prix`, `auteur`, `contenu`, `nom`). | Renommer le champ/accesseur en `statut` partout (modèle, DTO, mapper, service, controller) — et mettre à jour la clé JSON lue par `index.html` si tu fais ce changement. |
| `controller/CommentaireController.java` | Routes au singulier (`/evenement/{id}/commentaire`, `/commentaire/{id}`) alors que les autres contrôleurs sont au pluriel (`/evenements`, `/utilisateurs`). | Renommer en `/evenements/{id}/commentaires` et `/commentaires/{id}` (penser à adapter les appels `fetch` dans `index.html`). |
| `model/Commentaire.java` | `@Table(name = "evenement_commentaire")` a gardé l'ancien nom de table d'avant le renommage de la classe (`EvenementCommentaire` → `Commentaire`). | Cosmétique, sans risque. Renommer en `commentaire` uniquement si tu veux que ce soit propre. |

## 2. Erreurs de compilation / appels cassés

**Rien trouvé.** Tous les appels à `evenementRepository`, `commentaireRepository`, `utilisateurRepository` et aux 3 mappers correspondent à des méthodes existantes. Les injections se font par constructeur (aucun appel statique), aucun import manquant.

## 3. Séparation des responsabilités

**Conforme.** Aucun `Mapper` n'appelle de `Repository`. Les 3 `Service` (`EvenementService`, `CommentaireService`, `UtilisateurService`) délèguent bien toutes les conversions à leur `Mapper` injecté — plus de mapping manuel dans les services.

---

*Points 1 et 3 : aucune urgence avant la soutenance, ce sont des améliorations de cohérence, pas des bugs.*

