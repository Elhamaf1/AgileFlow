package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> trouverTous() {
        return ResponseEntity.ok(utilisateurService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.trouverParId(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UtilisateurDTO> trouverParEmail(@PathVariable String email) {
        return ResponseEntity.ok(utilisateurService.trouverParEmail(email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody UtilisateurDTO dto) {
        return ResponseEntity.ok(utilisateurService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        utilisateurService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}