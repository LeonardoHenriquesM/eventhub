package groupe13.esgi.gestionnaireEvenement.repository;

import groupe13.esgi.gestionnaireEvenement.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
}