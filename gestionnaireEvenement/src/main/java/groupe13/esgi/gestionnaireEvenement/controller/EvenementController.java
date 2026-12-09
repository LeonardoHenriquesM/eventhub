package groupe13.esgi.gestionnaireEvenement.controller;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.dto.ReponseApi;
import groupe13.esgi.gestionnaireEvenement.service.EvenementService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/evenements")
@CrossOrigin(origins = "*") // Pour CORS avec l'index

public class EvenementController {

    private final EvenementService service;

    public EvenementController(EvenementService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ReponseApi<List<EvenementDTO>>> getAll() {
        List<EvenementDTO> events = service.findAll();
        return ResponseEntity.ok(ReponseApi.de("Liste récupérée", events));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReponseApi<EvenementDTO>> getById(@PathVariable Long id) {
        EvenementDTO event = service.findById(id);
        return ResponseEntity.ok(ReponseApi.de("Événement récupéré", event));
    }

    @PostMapping
    public ResponseEntity<ReponseApi<EvenementDTO>> create(@Valid @RequestBody EvenementDTO dto) {
        EvenementDTO created = service.create(dto);
        URI uri = URI.create("/api/v1/evenements/" + created.id());
        return ResponseEntity.created(uri)
                .body(ReponseApi.de("Événement créé", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReponseApi<EvenementDTO>> update(@PathVariable Long id, @Valid @RequestBody EvenementDTO dto) {
        EvenementDTO updated = service.update(id, dto);
        return ResponseEntity.ok(ReponseApi.de("Événement modif", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ReponseApi<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ReponseApi.de("Événement supp", null));
    }
}