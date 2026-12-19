package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.AffectationTask;
import ma.ensa.AgileFlow.enums.StatutTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AffectationTaskRepository extends JpaRepository<AffectationTask, Long> {
    List<AffectationTask> findByTaskId(Long taskId);
    List<AffectationTask> findByDeveloppeurId(Long developpeurId);
    boolean existsByTaskIdAndDeveloppeurId(Long taskId, Long developpeurId);
    // charge de travail d'un développeur : nombre de tâches non terminées
    long countByDeveloppeurIdAndTaskStatutNot(Long developpeurId, StatutTask statut);
}