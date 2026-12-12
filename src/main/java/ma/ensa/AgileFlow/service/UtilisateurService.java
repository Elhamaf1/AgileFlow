package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurService {
    private final UtilisateurRepository utilisateurRepository;
    public UtilisateurService(
            UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // Trouver un utilisateur par son ID
    public UtilisateurDTO trouverParId(Long id) {
        Utilisateur utilisateur = utilisateurRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Utilisateur introuvable"
                ));

        return convertirEnDTO(utilisateur);
    }

    // Modifier le profil
    public UtilisateurDTO modifierProfil(
            Long id, UtilisateurDTO dto) {

        Utilisateur utilisateur = utilisateurRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Utilisateur introuvable"
                ));

        if (!utilisateur.getEmail().equals(dto.getEmail())
                && utilisateurRepository.existsByEmail(dto.getEmail())) {

            throw new IllegalArgumentException(
                    "Cet email est déjà utilisé"
            );
        }

        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());

        Utilisateur sauvegarde =
                utilisateurRepository.save(utilisateur);

        return convertirEnDTO(sauvegarde);
    }

    private UtilisateurDTO convertirEnDTO(Utilisateur utilisateur) {

        return new UtilisateurDTO(
                utilisateur.getId(),
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getEmail()
        );
    }
}
