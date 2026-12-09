package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EvenementService {

    private final EvenementRepository evenementRepository;

    public List<EvenementDTO> findAll() {
        return evenementRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public EvenementDTO findById(Long id) {
        return evenementRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("L'id permet pas de trouver l'événement" + id));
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
            public EvenementDTO update(Long id, EvenementDTO dto){
        Evenement evenement = evenementRepository.findById(id).orElseThrow(() -> new ExceptionRessourcePasTrouve("L'id permet pas de trouver l'événement" + id));

        evenement.setTitre(dto.titre());
        evenement.setDescription(dto.description());
        evenement.setDateEvenement(dto.dateEvenement());
        evenement.setPrix(dto.prix());
        evenement.setStatus(dto.status());

        Evenement sauvegarde = evenementRepository.save(evenement);
        return toDTO(sauvegarde);
    }

    @Transactional
    public EvenementDTO create(EvenementDTO dto) {
        log.info("Création de l'événement : {}", dto.titre());

        Evenement evenement = new Evenement();
        evenement.setTitre(dto.titre());
        evenement.setDescription(dto.description());
        evenement.setDateEvenement(dto.dateEvenement());
        evenement.setPrix(dto.prix());
        evenement.setStatus(dto.status());

        Evenement sauvegarde = evenementRepository.save(evenement);
        return toDTO(sauvegarde);
    }

    private EvenementDTO toDTO(Evenement e) {
        return new EvenementDTO(
                e.getId(),
                e.getTitre(),
                e.getDescription(),
                e.getDateEvenement(),
                e.getPrix(),
                e.getStatus()
        );
    }
}