package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.Sprint;
import ma.ensa.AgileFlow.enums.StatutSprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {
    List<Sprint> findByProjetIdOrderByDateDebutAsc(Long projetId);
    List<Sprint> findByProjetIdAndStatut(Long projetId, StatutSprint statut);
    Optional<Sprint> findFirstByProjetIdAndStatut(Long projetId, StatutSprint statut);
    // un seul sprint EN_COURS à la fois par projet
    boolean existsByProjetIdAndStatut(Long projetId, StatutSprint statut);
}