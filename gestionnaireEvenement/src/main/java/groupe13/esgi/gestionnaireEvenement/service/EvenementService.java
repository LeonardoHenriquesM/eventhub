package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;
import groupe13.esgi.gestionnaireEvenement.mapper.EvenementMapper;
import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EvenementService {

    private final EvenementRepository evenementRepository;
    private final EvenementMapper evenementMapper;

    public List<EvenementDTO> findAll() {
        List<Evenement> evenements = evenementRepository.findAll();
        List<EvenementDTO> listeEvenementsDTO = new ArrayList<>();
        for (Evenement e : evenements) {
            listeEvenementsDTO.add(evenementMapper.toDTO(e));
        }

        return listeEvenementsDTO;
    }

    public EvenementDTO findById(Long id) {
        Evenement evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("L'id permet pas de trouver l'événement" + id));

        return evenementMapper.toDTO(evenement);
    }

    @Transactional
    public void delete(Long id) {
        Evenement evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("L'id permet pas de trouver l'événement" + id));

        // On efface les inscriptions avant de supprimer l'événement (copie car on modifie la liste en la parcourant)
        for (Utilisateur u : new HashSet<>(evenement.getParticipants())) {
            u.desinscrire(evenement);
        }
        evenementRepository.delete(evenement);
    }

    @Transactional
    public EvenementDTO update(Long id, EvenementDTO dto) {
        Evenement evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("L'id permet pas de trouver l'événement" + id));

        evenementMapper.miseAJourEntite(evenement, dto);

        Evenement sauvegarde = evenementRepository.save(evenement);
        return evenementMapper.toDTO(sauvegarde);
    }

    @Transactional
    public EvenementDTO create(EvenementDTO dto) {
        log.info("Création de l'événement : {}", dto.titre());
        Evenement evenement = evenementMapper.toEntity(dto);

        Evenement sauvegarde = evenementRepository.save(evenement);
        return evenementMapper.toDTO(sauvegarde);
    }
}