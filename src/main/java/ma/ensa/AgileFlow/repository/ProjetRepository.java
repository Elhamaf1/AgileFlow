package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.enums.StatutProjet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {
    List<Projet> findByStatut(StatutProjet statut);
    Page<Projet> findByStatut(StatutProjet statut, Pageable pageable);
    boolean existsByNom(String nom);

    // tous les projets auxquels participe un utilisateur
    @Query("SELECT m.projet FROM MembreProjet m WHERE m.utilisateur.id = :utilisateurId")
    List<Projet> findByUtilisateurId(@Param("utilisateurId") Long utilisateurId);
}