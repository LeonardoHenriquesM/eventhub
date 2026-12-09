package groupe13.esgi.gestionnaireEvenement.dto;

import groupe13.esgi.gestionnaireEvenement.model.EvenementStatut;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record EvenementDTO(
        Long id,
        @NotBlank(message = "Titre obligé") String titre,
        String description,
        @NotNull(message = "Date obligée") LocalDate dateEvenement,
        @PositiveOrZero(message = "Écrivez un prix valide") double prix,
        @NotNull(message = "Statut obligé") EvenementStatut status
) {}