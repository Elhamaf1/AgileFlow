package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.ProjetDTO;
import ma.ensa.AgileFlow.entity.MembreProjet;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.enums.RoleProjet;
import ma.ensa.AgileFlow.enums.StatutProjet;
import ma.ensa.AgileFlow.repository.MembreProjetRepository;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final MembreProjetRepository membreProjetRepository;

    public ProjetService(
            ProjetRepository projetRepository,
            UtilisateurRepository utilisateurRepository,
            MembreProjetRepository membreProjetRepository) {
        this.projetRepository = projetRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.membreProjetRepository = membreProjetRepository;
    }

    // Créer un projet
    @Transactional
    public ProjetDTO creerProjet(ProjetDTO dto, Long createurId) {

        Utilisateur createur = utilisateurRepository
                .findById(createurId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Utilisateur introuvable"
                ));

        Projet projet = new Projet();
        projet.setNom(dto.getNom());
        projet.setDescription(dto.getDescription());
        projet.setDateCreation(LocalDateTime.now());
        projet.setStatut(StatutProjet.ACTIF);

        // Enregistrer le projet
        projetRepository.save(projet);

        // Ajouter automatiquement le créateur comme Product Owner
        MembreProjet membre = new MembreProjet();
        membre.setUtilisateur(createur);
        membre.setProjet(projet);
        membre.setRole(RoleProjet.PRODUCT_OWNER);
        membre.setDateAjout(LocalDateTime.now());
        membreProjetRepository.save(membre);
        return convertirEnDTO(projet);
    }

    // Modifier un projet
    public ProjetDTO modifierProjet(Long projetId, ProjetDTO dto, Long utilisateurId) {
        verifierProductOwner(projetId, utilisateurId);
        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Projet introuvable"
                ));
        projet.setNom(dto.getNom());
        projet.setDescription(dto.getDescription());
        if (dto.getStatut() != null) {
            projet.setStatut(dto.getStatut());
        }
        return convertirEnDTO(projetRepository.save(projet));
    }

    // Supprimer un projet
    public void supprimerProjet(Long projetId, Long utilisateurId) {
        verifierProductOwner(projetId, utilisateurId);
        if (!projetRepository.existsById(projetId)) {
            throw new IllegalArgumentException(
                    "Projet introuvable"
            );
        }
        projetRepository.deleteById(projetId);
    }

    // Lister les projets d'un utilisateur
    public List<ProjetDTO> listerProjets(Long utilisateurId) {
        return membreProjetRepository
                .findByUtilisateurId(utilisateurId)
                .stream()
                .map(MembreProjet::getProjet)
                .map(this::convertirEnDTO)
                .toList();
    }
    // Vérifier que l'utilisateur est Product Owner
    private void verifierProductOwner(
            Long projetId, Long utilisateurId) {
        MembreProjet membre = membreProjetRepository
                .findByUtilisateurIdAndProjetId(
                        utilisateurId, projetId
                )
                .orElseThrow(() -> new IllegalArgumentException(
                        "Vous n'êtes pas membre de ce projet"
                ));
        if (membre.getRole() != RoleProjet.PRODUCT_OWNER) {
            throw new IllegalStateException(
                    "Seul le Product Owner peut effectuer cette action"
            );
        }
    }
    private ProjetDTO convertirEnDTO(Projet projet) {
        return new ProjetDTO(
                projet.getId(),
                projet.getNom(),
                projet.getDescription(),
                projet.getStatut()
        );
    }
}
