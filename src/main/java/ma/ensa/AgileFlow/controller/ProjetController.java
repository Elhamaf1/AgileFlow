package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.ProjetDTO;
import ma.ensa.AgileFlow.enums.StatutProjet;
import ma.ensa.AgileFlow.service.ProjetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets")
@RequiredArgsConstructor
public class ProjetController {

    private final ProjetService projetService;

    @PostMapping
    public ResponseEntity<ProjetDTO> creer(@Valid @RequestBody ProjetDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projetService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProjetDTO>> trouverTous() {
        return ResponseEntity.ok(projetService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(projetService.trouverParId(id));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<ProjetDTO>> trouverParStatut(
            @PathVariable StatutProjet statut) {
        return ResponseEntity.ok(projetService.trouverParStatut(statut));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody ProjetDTO dto) {
        return ResponseEntity.ok(projetService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        projetService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}