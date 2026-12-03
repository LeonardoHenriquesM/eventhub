package groupe13.esgi.gestionnaireEvenement.repository;

import groupe13.esgi.gestionnaireEvenement.model.Evenement;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EvenementRepository extends JpaRepository<Evenement, Long> {

    @Override
    @NonNull
    @Query("SELECT DISTINCT e FROM Evenement e LEFT JOIN FETCH e.comments")
    List<Evenement> findAll();

    @Override
    @NonNull
    @Query("SELECT e FROM Evenement e LEFT JOIN FETCH e.comments WHERE e.id = :id")
    Optional<Evenement> findById(@NonNull @Param("id") Long id);
}