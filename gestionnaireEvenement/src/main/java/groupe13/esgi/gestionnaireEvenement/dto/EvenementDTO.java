package groupe13.esgi.gestionnaireEvenement.dto;

import groupe13.esgi.gestionnaireEvenement.model.EvenementStatut;
import java.time.LocalDate;

public record EvenementDTO(
        Long id,
        String titre,
        String description,
        LocalDate dateEvenement,
        double prix,
        EvenementStatut status
) {}