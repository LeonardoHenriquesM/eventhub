package groupe13.esgi.gestionnaireEvenement.mapper;

import groupe13.esgi.gestionnaireEvenement.dto.CommentaireDTO;
import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Commentaire;
import org.springframework.stereotype.Component;

@Component
public class CommentaireMapper {

    public CommentaireDTO toDTO(Commentaire c) {
        return new CommentaireDTO(
                c.getId(),
                c.getAuteur(),
                c.getContenu(),
                c.getEvenement().getId()
        );
    }

    public Commentaire toEntity(CommentaireDTO dto, Evenement evenement) {
        Commentaire commentaire = new Commentaire();
        commentaire.setAuteur(dto.auteur());
        commentaire.setContenu(dto.contenu());
        commentaire.setEvenement(evenement);
        return commentaire;
    }

    public void miseAJourEntite(Commentaire commentaire , CommentaireDTO dto){
        commentaire.setAuteur(dto.auteur());
        commentaire.setContenu(dto.contenu());
    }
}