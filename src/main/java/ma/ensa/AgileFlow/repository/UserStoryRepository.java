package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.UserStory;
import ma.ensa.AgileFlow.enums.StatutUserStory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    List<UserStory> findByEpicId(Long epicId);
    List<UserStory> findBySprintBacklogId(Long sprintBacklogId);
    List<UserStory> findByProductBacklogIdAndStatut(Long productBacklogId, StatutUserStory statut);
    // US du Product Backlog pas encore affectées à un sprint
    List<UserStory> findByProductBacklogIdAndSprintBacklogIsNull(Long productBacklogId);

    // recherche + pagination (liste du Product Backlog)
    Page<UserStory> findByProductBacklogIdAndTitreContainingIgnoreCase(
            Long productBacklogId, String terme, Pageable pageable);
    long countBySprintBacklogIdAndStatut(Long sprintBacklogId, StatutUserStory statut);

    /*Tri par priorité MoSCoW.*/
    @Query(""" 
           SELECT u FROM UserStory u
           WHERE u.productBacklog.id = :backlogId
           ORDER BY CASE u.priorite
                      WHEN ma.ensa.AgileFlow.enums.Priorite.MUST_HAVE   THEN 1
                      WHEN ma.ensa.AgileFlow.enums.Priorite.SHOULD_HAVE THEN 2
                      WHEN ma.ensa.AgileFlow.enums.Priorite.COULD_HAVE  THEN 3
                      WHEN ma.ensa.AgileFlow.enums.Priorite.WONT_HAVE   THEN 4
                      ELSE 5 END,
                    u.id
           """)
    List<UserStory> findBacklogOrderByPriorite(@Param("backlogId") Long backlogId);

    @Query("""
           SELECT COALESCE(SUM(u.storyPoints), 0) FROM UserStory u
           WHERE u.sprintBacklog.id = :sprintBacklogId AND u.statut = :statut
           """)
    int sumStoryPointsBySprintBacklogAndStatut(@Param("sprintBacklogId") Long sprintBacklogId,
                                               @Param("statut") StatutUserStory statut);
}