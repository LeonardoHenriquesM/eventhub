package groupe13.esgi.gestionnaireEvenement.mapper;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import org.springframework.stereotype.Component;

@Component
public class EvenementMapper {

    public EvenementDTO toDTO(Evenement e) {
        return new EvenementDTO(
                e.getId(),
                e.getTitre(),
                e.getDescription(),
                e.getDateEvenement(),
                e.getPrix(),
                e.getStatus()
        );
    }

    public Evenement toEntity(EvenementDTO dto) {
        Evenement evenement = new Evenement();
        evenement.setTitre(dto.titre());
        evenement.setDescription(dto.description());
        evenement.setDateEvenement(dto.dateEvenement());
        evenement.setPrix(dto.prix());
        evenement.setStatus(dto.status());
        return evenement;
    }

    public void miseAJourEntite(Evenement evenement , EvenementDTO dto){
        evenement.setTitre(dto.titre());
        evenement.setDescription(dto.description());
        evenement.setDateEvenement(dto.dateEvenement());
        evenement.setPrix(dto.prix());
        evenement.setStatus(dto.status());
    }
}