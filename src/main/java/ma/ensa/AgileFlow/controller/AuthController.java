
package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.LoginRequest;
import ma.ensa.AgileFlow.dto.RegisterRequest;
import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Inscription
    @PostMapping("/register")
    public ResponseEntity<UtilisateurDTO> inscrire(
            @Valid @RequestBody RegisterRequest request) {

        UtilisateurDTO utilisateur = authService.inscrire(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(utilisateur);
    }

    // Connexion
    @PostMapping("/login")
    public ResponseEntity<UtilisateurDTO> connecter(
            @Valid @RequestBody LoginRequest request) {

        UtilisateurDTO utilisateur = authService.connecter(request);
        return ResponseEntity.ok(utilisateur);
    }
}
