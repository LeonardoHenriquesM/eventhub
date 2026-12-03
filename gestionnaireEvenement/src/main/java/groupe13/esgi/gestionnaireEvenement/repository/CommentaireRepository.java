package groupe13.esgi.gestionnaireEvenement.repository;

import groupe13.esgi.gestionnaireEvenement.model.EvenementCommentaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentaireRepository extends JpaRepository<EvenementCommentaire, Long> {

    @Query("SELECT c FROM EvenementCommentaire c JOIN FETCH c.evenement WHERE c.evenement.id = :evenementId")
    List<EvenementCommentaire> findByEvenementId(@Param("evenementId") Long evenementId);
}