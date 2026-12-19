package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.Epic;
import ma.ensa.AgileFlow.enums.StatutEpic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {
    List<Epic> findByProductBacklogId(Long productBacklogId);
    List<Epic> findByProductBacklogIdAndStatut(Long productBacklogId, StatutEpic statut);
    List<Epic> findByTitreContainingIgnoreCase(String terme);
    long countByProductBacklogId(Long productBacklogId);
}