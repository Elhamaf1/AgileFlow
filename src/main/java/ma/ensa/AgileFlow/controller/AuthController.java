package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.InscriptionRequestDTO;
import ma.ensa.AgileFlow.dto.ConnexionRequestDTO;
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

    @PostMapping("/inscription")
    public ResponseEntity<UtilisateurDTO> inscrire(
            @Valid @RequestBody InscriptionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.inscrire(request));
    }

    @PostMapping("/connexion")
    public ResponseEntity<UtilisateurDTO> connecter(
            @Valid @RequestBody ConnexionRequestDTO request) {
        return ResponseEntity.ok(authService.connecter(request));
    }
}