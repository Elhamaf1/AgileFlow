package ma.ensa.AgileFlow.repository;

import ma.ensa.AgileFlow.entity.Projet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetRepository extends JpaRepository<Projet, Long> {
}