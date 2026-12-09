package groupe13.esgi.gestionnaireEvenement.controller;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.dto.ReponseApi;
import groupe13.esgi.gestionnaireEvenement.dto.UtilisateurDTO;
import groupe13.esgi.gestionnaireEvenement.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UtilisateurController {

    private final UtilisateurService service;

    @GetMapping("/utilisateurs")
    public ResponseEntity<ReponseApi<List<UtilisateurDTO>>> getAll() {
        return ResponseEntity.ok(ReponseApi.de("Liste des utilisateurs", service.findAll()));
    }

    @PostMapping("/utilisateurs")
    public ResponseEntity<ReponseApi<UtilisateurDTO>> create(@Valid @RequestBody UtilisateurDTO dto) {
        UtilisateurDTO cree = service.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/utilisateurs/" + cree.id()))
                .body(ReponseApi.de("Utilisateur créé", cree));
    }

    @PostMapping("/utilisateurs/{id}/evenements/{evenementId}")
    public ResponseEntity<ReponseApi<Void>> inscrire(@PathVariable Long id, @PathVariable Long evenementId) {
        service.inscrire(id, evenementId);
        return ResponseEntity.ok(ReponseApi.de("Inscription ok", null));
    }

    @DeleteMapping("/utilisateurs/{id}/evenements/{evenementId}")
    public ResponseEntity<ReponseApi<Void>> desinscrire(@PathVariable Long id, @PathVariable Long evenementId) {
        service.desinscrire(id, evenementId);
        return ResponseEntity.ok(ReponseApi.de("Désinscription ok", null));
    }

    @GetMapping("/utilisateurs/{id}/evenements")
    public ResponseEntity<ReponseApi<List<EvenementDTO>>> evenementsDe(@PathVariable Long id) {
        return ResponseEntity.ok(ReponseApi.de("Événements de l'utilisateur", service.evenementsDe(id)));
    }

    @GetMapping("/evenements/{evenementId}/participants")
    public ResponseEntity<ReponseApi<List<UtilisateurDTO>>> participantsDe(@PathVariable Long evenementId) {
        return ResponseEntity.ok(ReponseApi.de("Participants", service.participantsDe(evenementId)));
    }
}