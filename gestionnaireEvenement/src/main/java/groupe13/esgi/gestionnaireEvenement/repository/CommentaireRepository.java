package groupe13.esgi.gestionnaireEvenement.repository;

import groupe13.esgi.gestionnaireEvenement.model.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentaireRepository extends JpaRepository<Commentaire, Long> {

    @Query("SELECT c FROM Commentaire c JOIN FETCH c.evenement WHERE c.evenement.id = :evenementId")
    List<Commentaire> findByEvenementId(@Param("evenementId") Long evenementId);
}