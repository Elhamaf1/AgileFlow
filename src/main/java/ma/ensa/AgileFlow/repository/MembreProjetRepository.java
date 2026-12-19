package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.MembreProjet;
import ma.ensa.AgileFlow.enums.RoleProjet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MembreProjetRepository extends JpaRepository<MembreProjet, Long> {
    List<MembreProjet> findByProjetId(Long projetId);
    List<MembreProjet> findByUtilisateurId(Long utilisateurId);
    List<MembreProjet> findByProjetIdAndRole(Long projetId, RoleProjet role);
    Optional<MembreProjet> findByUtilisateurIdAndProjetId(Long utilisateurId, Long projetId);
    boolean existsByUtilisateurIdAndProjetId(Long utilisateurId, Long projetId);
}