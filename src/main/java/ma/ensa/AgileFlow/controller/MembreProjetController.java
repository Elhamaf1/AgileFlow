package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.MembreProjetDTO;
import ma.ensa.AgileFlow.service.MembreProjetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membres-projet")
@RequiredArgsConstructor
public class MembreProjetController {

    private final MembreProjetService membreProjetService;

    @PostMapping
    public ResponseEntity<MembreProjetDTO> ajouter(
            @Valid @RequestBody MembreProjetDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(membreProjetService.ajouter(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembreProjetDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(membreProjetService.trouverParId(id));
    }

    @GetMapping("/projet/{projetId}")
    public ResponseEntity<List<MembreProjetDTO>> trouverParProjet(
            @PathVariable Long projetId) {
        return ResponseEntity.ok(membreProjetService.trouverParProjet(projetId));
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<MembreProjetDTO>> trouverParUtilisateur(
            @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(membreProjetService.trouverParUtilisateur(utilisateurId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembreProjetDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody MembreProjetDTO dto) {
        return ResponseEntity.ok(membreProjetService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        membreProjetService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}