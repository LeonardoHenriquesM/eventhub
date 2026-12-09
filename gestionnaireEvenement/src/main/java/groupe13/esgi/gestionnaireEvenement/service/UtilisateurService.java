package groupe13.esgi.gestionnaireEvenement.service;

import groupe13.esgi.gestionnaireEvenement.dto.EvenementDTO;
import groupe13.esgi.gestionnaireEvenement.dto.UtilisateurDTO;
import groupe13.esgi.gestionnaireEvenement.exception.ExceptionRessourcePasTrouve;
import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;
import groupe13.esgi.gestionnaireEvenement.repository.EvenementRepository;
import groupe13.esgi.gestionnaireEvenement.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final EvenementRepository evenementRepository;

    public List<UtilisateurDTO> findAll() {
        return utilisateurRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Transactional
    public UtilisateurDTO create(UtilisateurDTO dto) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.nom());
        return toDTO(utilisateurRepository.save(utilisateur));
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
        return trouverUtilisateur(utilisateurId).getEvenements().stream()
                .map(e -> new EvenementDTO(e.getId(), e.getTitre(), e.getDescription(),
                        e.getDateEvenement(), e.getPrix(), e.getStatus()))
                .toList();
    }

    public List<UtilisateurDTO> participantsDe(Long evenementId) {
        return trouverEvenement(evenementId).getParticipants().stream()
                .map(this::toDTO)
                .toList();
    }

    private Utilisateur trouverUtilisateur(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Utilisateur introuvable : " + id));
    }

    private Evenement trouverEvenement(Long id) {
        return evenementRepository.findById(id)
                .orElseThrow(() -> new ExceptionRessourcePasTrouve("Événement introuvable : " + id));
    }

    private UtilisateurDTO toDTO(Utilisateur u) {
        return new UtilisateurDTO(u.getId(), u.getNom());
    }
}
