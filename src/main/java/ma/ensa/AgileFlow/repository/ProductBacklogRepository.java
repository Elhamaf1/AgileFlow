package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {
    Optional<ProductBacklog> findByProjetId(Long projetId);
    boolean existsByProjetId(Long projetId);
}