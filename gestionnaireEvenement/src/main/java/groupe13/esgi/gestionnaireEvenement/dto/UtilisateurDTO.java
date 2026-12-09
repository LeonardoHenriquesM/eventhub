package groupe13.esgi.gestionnaireEvenement.dto;

import jakarta.validation.constraints.NotBlank;

public record UtilisateurDTO(
        Long id,
        @NotBlank(message = "Le nom est obligatoire") String nom
) {}
