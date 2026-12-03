package groupe13.esgi.gestionnaireEvenement.dto;

import jakarta.validation.constraints.NotBlank;

public record CommentaireDTO(
        Long id,
        @NotBlank(message = "L'auteur est obligatoire") String auteur,
        @NotBlank(message = "Le contenu est obligatoire") String contenu,
        Long evenementId
) {}