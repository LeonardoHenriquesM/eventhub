package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.dto.CommentaireDTO;
import groupe13.esgi.gestionnaireEvenement.mapper.CommentaireMapper;
import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Commentaire;
import groupe13.esgi.gestionnaireEvenement.repository.CommentaireRepository;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentaireService {

    private final CommentaireRepository commentaireRepository;
    private final EvenementRepository evenementRepository;
    private final CommentaireMapper commentaireMapper;

    public List<CommentaireDTO> findByEvenementId(Long evenementId) {
        if (!evenementRepository.existsById(evenementId)) {
            throw new ExceptionRessourcePasTrouve("Événement introuvable avec l'id : " + evenementId);
        }
        List<Commentaire> commentaire = commentaireRepository.findByEvenementId(evenementId);
        List<CommentaireDTO> listeCommentairesDTO = new ArrayList<>();
        for (Commentaire c : commentaire) {
            listeCommentairesDTO.add(commentaireMapper.toDTO(c));
        }

        return listeCommentairesDTO;
    }

    @Transactional
    public CommentaireDTO create(Long evenementId, CommentaireDTO dto) {
        Evenement evenement = evenementRepository.findById(evenementId)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Événement introuvable avec l'id : " + evenementId));

        log.info("Création d'un commentaire par : {}", dto.auteur());
        Commentaire commentaire = commentaireMapper.toEntity(dto, evenement);

        Commentaire sauvegarde = commentaireRepository.save(commentaire);
        return commentaireMapper.toDTO(sauvegarde);
    }

    @Transactional
    public CommentaireDTO update(Long id, CommentaireDTO dto) {
        Commentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Commentaire introuvable : " + id));

        commentaireMapper.miseAJourEntite(commentaire, dto);

        Commentaire sauvegarde = commentaireRepository.save(commentaire);
        return commentaireMapper.toDTO(sauvegarde);
    }
    @Transactional
    public void delete(Long id) {
        if (!commentaireRepository.existsById(id)) {
            throw new ExceptionRessourcePasTrouve("Commentaire introuvable avec l'id : " + id);
        }
        commentaireRepository.deleteById(id);
    }
}