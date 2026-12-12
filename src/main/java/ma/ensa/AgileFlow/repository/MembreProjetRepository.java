package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.MembreProjet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MembreProjetRepository extends JpaRepository<MembreProjet, Long> {
    List<MembreProjet> findByProjetId(Long projetId);
    List<MembreProjet> findByUtilisateurId(Long utilisateurId);
    Optional<MembreProjet> findByUtilisateurIdAndProjetId(Long utilisateurId, Long projetId);
    boolean existsByUtilisateurIdAndProjetId(Long utilisateurId, Long projetId);
}