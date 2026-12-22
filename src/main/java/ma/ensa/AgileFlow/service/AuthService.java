
package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.InscriptionRequestDTO;
import ma.ensa.AgileFlow.dto.ConnexionRequestDTO;
import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.mapper.UtilisateurMapper;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;

@Service
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final UtilisateurMapper utilisateurMapper;

    public AuthService(
            UtilisateurRepository utilisateurRepository,
            PasswordEncoder passwordEncoder,
            UtilisateurMapper utilisateurMapper) {

        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.utilisateurMapper = utilisateurMapper;
    }

    // Inscription
    public UtilisateurDTO inscrire(InscriptionRequestDTO request) {

        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé");
        }

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setNom(request.getNom());
        utilisateur.setPrenom(request.getPrenom());
        utilisateur.setEmail(request.getEmail());
        utilisateur.setMotDePasse(
                passwordEncoder.encode(request.getMotDePasse())
        );

        Utilisateur sauvegarde = utilisateurRepository.save(utilisateur);

        return convertirEnDTO(sauvegarde);
    }

    // Connexion
    public UtilisateurDTO connecter(ConnexionRequestDTO request) {

        Utilisateur utilisateur = utilisateurRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Email ou mot de passe incorrect"
                        )
                );

        if (!passwordEncoder.matches(
                request.getMotDePasse(),
                utilisateur.getMotDePasse())) {

            throw new IllegalArgumentException(
                    "Email ou mot de passe incorrect"
            );
        }

        return convertirEnDTO(utilisateur);
    }

    // Conversion Entity vers DTO avec MapStruct
    private UtilisateurDTO convertirEnDTO(Utilisateur utilisateur) {
        return utilisateurMapper.toDTO(utilisateur);
    }
}
