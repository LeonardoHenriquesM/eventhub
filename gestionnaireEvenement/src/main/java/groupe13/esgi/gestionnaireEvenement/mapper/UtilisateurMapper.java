package groupe13.esgi.gestionnaireEvenement.mapper;

import groupe13.esgi.gestionnaireEvenement.dto.UtilisateurDTO;
import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    public UtilisateurDTO toDTO(Utilisateur u) {
        return new UtilisateurDTO(
                u.getId(),
                u.getNom()
        );
    }

    public Utilisateur toEntity(UtilisateurDTO dto) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.nom());
        return utilisateur;
    }
}