package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.dto.UtilisateurDTO;
import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.mapper.EvenementMapper;
import groupe13.esgi.gestionnaireEvenement.mapper.UtilisateurMapper;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;
import groupe13.esgi.gestionnaireEvenement.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final EvenementRepository evenementRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final EvenementMapper evenementMapper;

    public List<UtilisateurDTO> findAll() {
        List<Utilisateur> utilisateurs = utilisateurRepository.findAll();
        List<UtilisateurDTO> listeDTO = new ArrayList<>();
        for (Utilisateur u : utilisateurs) {
            listeDTO.add(utilisateurMapper.toDTO(u));
        }
        return listeDTO;
    }

    @Transactional
    public UtilisateurDTO create(UtilisateurDTO dto) {
        Utilisateur utilisateur = utilisateurMapper.toEntity(dto);
        Utilisateur sauvegarde = utilisateurRepository.save(utilisateur);
        return utilisateurMapper.toDTO(sauvegarde);
    }

    @Transactional
    public void inscrire(Long utilisateurId, Long evenementId) {
        Utilisateur utilisateur = trouverUtilisateur(utilisateurId);
        Evenement evenement = trouverEvenement(evenementId);
        utilisateur.inscrire(evenement);
        // Pas besoin de save() : à la fin du @Transactional, Spring voit
        // que la feuille a changé et l'enregistre tout seul.
    }

    @Transactional
    public void desinscrire(Long utilisateurId, Long evenementId) {
        Utilisateur utilisateur = trouverUtilisateur(utilisateurId);
        Evenement evenement = trouverEvenement(evenementId);
        utilisateur.desinscrire(evenement);
    }

    public List<EvenementDTO> evenementsDe(Long utilisateurId) {
        Utilisateur utilisateur = trouverUtilisateur(utilisateurId);
        List<EvenementDTO> listeDTO = new ArrayList<>();
        for (Evenement e : utilisateur.getEvenements()) {
            listeDTO.add(evenementMapper.toDTO(e));
        }
        return listeDTO;
    }

    public List<UtilisateurDTO> participantsDe(Long evenementId) {
        Evenement evenement = trouverEvenement(evenementId);
        List<UtilisateurDTO> listeDTO = new ArrayList<>();
        for (Utilisateur u : evenement.getParticipants()) {
            listeDTO.add(utilisateurMapper.toDTO(u));
        }
        return listeDTO;
    }

    private Utilisateur trouverUtilisateur(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Utilisateur introuvable : " + id));
    }

    private Evenement trouverEvenement(Long id) {
        return evenementRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Événement introuvable : " + id));
    }
}