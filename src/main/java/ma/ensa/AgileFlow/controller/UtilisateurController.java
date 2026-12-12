
package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    // Consulter un utilisateur
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(
                utilisateurService.trouverParId(id)
        );
    }

    // Modifier le profil
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> modifierProfil(
            @PathVariable Long id,
            @Valid @RequestBody UtilisateurDTO dto) {

        return ResponseEntity.ok(
                utilisateurService.modifierProfil(id, dto)
        );
    }
}
