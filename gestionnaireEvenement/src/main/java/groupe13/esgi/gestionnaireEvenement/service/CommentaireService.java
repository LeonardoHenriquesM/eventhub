package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.dto.CommentaireDTO;
import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.EvenementCommentaire;
import groupe13.esgi.gestionnaireEvenement.repository.CommentaireRepository;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentaireService {

    private final CommentaireRepository commentaireRepository;
    private final EvenementRepository evenementRepository;

    public List<CommentaireDTO> findByEvenementId(Long evenementId) {
        if (!evenementRepository.existsById(evenementId)) {
            throw new ExceptionRessourcePasTrouve("Événement introuvable avec l'id : " + evenementId);
        }
        return commentaireRepository.findByEvenementId(evenementId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional
    public CommentaireDTO create(Long evenementId, CommentaireDTO dto) {
        Evenement evenement = evenementRepository.findById(evenementId)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Événement introuvable avec l'id : " + evenementId));

        EvenementCommentaire commentaire = new EvenementCommentaire();
        commentaire.setAuteur(dto.auteur());
        commentaire.setContenu(dto.contenu());
        commentaire.setEvenement(evenement);

        EvenementCommentaire sauvegarde = commentaireRepository.save(commentaire);
        return toDTO(sauvegarde);
    }

    @Transactional
    public CommentaireDTO update(Long id, CommentaireDTO dto) {
        EvenementCommentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Commentaire introuvable : " + id));

        commentaire.setAuteur(dto.auteur());
        commentaire.setContenu(dto.contenu());

        if (dto.evenementId() != null) {
            Evenement evenement = evenementRepository.findById(dto.evenementId())
                    .orElseThrow(() -> new ExceptionRessourcePasTrouve("Événement introuvable : " + dto.evenementId()));
            commentaire.setEvenement(evenement);
        }

        return toDTO(commentaireRepository.save(commentaire));
    }

    @Transactional
    public void delete(Long id) {
        if (!commentaireRepository.existsById(id)) {
            throw new ExceptionRessourcePasTrouve("Commentaire introuvable avec l'id : " + id);
        }
        commentaireRepository.deleteById(id);
    }

    private CommentaireDTO toDTO(EvenementCommentaire c) {
        return new CommentaireDTO(
                c.getId(),
                c.getAuteur(),
                c.getContenu(),
                c.getEvenement().getId()
        );
    }
}