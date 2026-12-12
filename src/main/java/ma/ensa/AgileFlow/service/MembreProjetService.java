package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.AjouterMembreRequest;
import ma.ensa.AgileFlow.dto.MembreProjetDTO;
import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.entity.MembreProjet;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.enums.RoleProjet;
import ma.ensa.AgileFlow.repository.MembreProjetRepository;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MembreProjetService {

    private final MembreProjetRepository membreProjetRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ProjetRepository projetRepository;

    public MembreProjetService(
            MembreProjetRepository membreProjetRepository,
            UtilisateurRepository utilisateurRepository,
            ProjetRepository projetRepository) {

        this.membreProjetRepository = membreProjetRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.projetRepository = projetRepository;
    }

    // Ajouter un membre
    public MembreProjetDTO ajouterMembre(
            Long projetId,
            AjouterMembreRequest request,
            Long demandeurId) {

        verifierProductOwner(projetId, demandeurId);

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Projet introuvable"
                ));

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Utilisateur introuvable"
                ));

        if (membreProjetRepository.existsByUtilisateurIdAndProjetId(
                        utilisateur.getId(), projetId)) {

            throw new IllegalArgumentException(
                    "Cet utilisateur est déjà membre du projet"
            );
        }

        MembreProjet membre = new MembreProjet();
        membre.setUtilisateur(utilisateur);
        membre.setProjet(projet);
        membre.setRole(request.getRole());
        membre.setDateAjout(LocalDateTime.now());

        return convertirEnDTO(membreProjetRepository.save(membre));
    }

    // Lister les membres d'un projet
    public List<MembreProjetDTO> listerMembres(Long projetId) {

        if (!projetRepository.existsById(projetId)) {
            throw new IllegalArgumentException(
                    "Projet introuvable"
            );
        }

        return membreProjetRepository
                .findByProjetId(projetId)
                .stream()
                .map(this::convertirEnDTO)
                .toList();
    }

    // Supprimer un membre
    public void supprimerMembre(
            Long projetId, Long membreId, Long demandeurId) {

        verifierProductOwner(projetId, demandeurId);
        MembreProjet membre = membreProjetRepository
                .findById(membreId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Membre introuvable"
                ));

        if (!membre.getProjet().getId().equals(projetId)) {
            throw new IllegalArgumentException(
                    "Ce membre n'appartient pas à ce projet"
            );
        }

        if (membre.getRole() == RoleProjet.PRODUCT_OWNER) {
            throw new IllegalStateException(
                    "Impossible de supprimer le Product Owner"
            );
        }

        membreProjetRepository.delete(membre);
    }

    // Modifier le rôle d'un membre
    public MembreProjetDTO changerRole(
            Long projetId,
            Long membreId,
            RoleProjet nouveauRole,
            Long demandeurId) {

        verifierProductOwner(projetId, demandeurId);
        MembreProjet membre = membreProjetRepository
                .findById(membreId)
                .orElseThrow(() -> new IllegalArgumentException("Membre introuvable"));

        if (!membre.getProjet().getId().equals(projetId)) {
            throw new IllegalArgumentException("Ce membre n'appartient pas à ce projet");
        }

        if (membre.getRole() == RoleProjet.PRODUCT_OWNER || nouveauRole == RoleProjet.PRODUCT_OWNER) {

            throw new IllegalArgumentException("Le rôle Product Owner ne peut pas être modifié ici");
        }
        membre.setRole(nouveauRole);
        return convertirEnDTO(membreProjetRepository.save(membre));
    }

    // Vérifier les droits du demandeur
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
                    "Seul le Product Owner peut gérer les membres"
            );
        }
    }

    // Conversion Entity vers DTO
    private MembreProjetDTO convertirEnDTO(MembreProjet membre) {

        Utilisateur utilisateur = membre.getUtilisateur();

        UtilisateurDTO utilisateurDTO = new UtilisateurDTO(
                utilisateur.getId(),
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getEmail()
        );

        return new MembreProjetDTO(
                membre.getId(),
                utilisateurDTO,
                membre.getRole()
        );
    }
}
