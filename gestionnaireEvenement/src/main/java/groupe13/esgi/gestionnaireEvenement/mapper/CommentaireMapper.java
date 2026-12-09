package groupe13.esgi.gestionnaireEvenement.mapper;

import groupe13.esgi.gestionnaireEvenement.dto.CommentaireDTO;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.EvenementCommentaire;
import org.springframework.stereotype.Component;

@Component
public class CommentaireMapper {

    public CommentaireDTO toDTO(EvenementCommentaire c) {
        return new CommentaireDTO(
                c.getId(),
                c.getAuteur(),
                c.getContenu(),
                c.getEvenement().getId()
        );
    }

    public EvenementCommentaire toEntity(CommentaireDTO dto, Evenement evenement) {
        EvenementCommentaire commentaire = new EvenementCommentaire();
        commentaire.setAuteur(dto.auteur());
        commentaire.setContenu(dto.contenu());
        commentaire.setEvenement(evenement);
        return commentaire;
    }
}