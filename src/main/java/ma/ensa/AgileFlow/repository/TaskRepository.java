package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.Task;
import ma.ensa.AgileFlow.enums.StatutTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserStoryId(Long userStoryId);
    List<Task> findByUserStoryIdAndStatut(Long userStoryId, StatutTask statut);
    // tâches en retard
    List<Task> findByDateEcheanceBeforeAndStatutNot(LocalDate date, StatutTask statut);
    long countByUserStoryId(Long userStoryId);
    long countByUserStoryIdAndStatutNot(Long userStoryId, StatutTask statut);
    // toutes les tâches d'un développeur (membre du projet)
    @Query("SELECT a.task FROM AffectationTask a WHERE a.developpeur.id = :membreId")
    List<Task> findByDeveloppeurId(@Param("membreId") Long membreId);
}