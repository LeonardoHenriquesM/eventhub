package groupe13.esgi.gestionnaireEvenement.controller;

import groupe13.esgi.gestionnaireEvenement.dto.CommentaireDTO;
import groupe13.esgi.gestionnaireEvenement.dto.ReponseApi;
import groupe13.esgi.gestionnaireEvenement.service.CommentaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CommentaireController {

    private final CommentaireService commentaireService;

    @GetMapping("/evenement/{evenementId}/commentaires")
    public ResponseEntity<ReponseApi<List<CommentaireDTO>>> findByEvenementId(@PathVariable Long evenementId) {
        List<CommentaireDTO> comments = commentaireService.findByEvenementId(evenementId);
        return ResponseEntity.ok(ReponseApi.de("Liste des commentaires", comments));
    }

    @PostMapping("/evenement/{evenementId}/commentaires")
    public ResponseEntity<ReponseApi<CommentaireDTO>> create(
            @PathVariable Long evenementId,
            @Valid @RequestBody CommentaireDTO dto) {
        CommentaireDTO created = commentaireService.create(evenementId, dto);
        URI location = URI.create("/api/v1/commentaires/" + created.id());
        return ResponseEntity.created(location).body(ReponseApi.de("Commentaire ajouté", created));
    }

    @PutMapping("/commentaires/{id}")
    public ResponseEntity<ReponseApi<CommentaireDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody CommentaireDTO dto) {
        CommentaireDTO updated = commentaireService.update(id, dto);
        return ResponseEntity.ok(ReponseApi.de("Commentaire mis à jour", updated));
    }

    @DeleteMapping("/commentaires/{id}")
    public ResponseEntity<ReponseApi<Void>> delete(@PathVariable Long id) {
        commentaireService.delete(id);
        return ResponseEntity.ok(ReponseApi.de("Commentaire supprimé", null));
    }
}