package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.SprintDTO;
import ma.ensa.AgileFlow.service.SprintService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprints")
@RequiredArgsConstructor
public class SprintController {

    private final SprintService sprintService;

    @PostMapping
    public ResponseEntity<SprintDTO> creer(@Valid @RequestBody SprintDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sprintService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<SprintDTO>> trouverTous() {
        return ResponseEntity.ok(sprintService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SprintDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(sprintService.trouverParId(id));
    }

    @GetMapping("/projet/{projetId}")
    public ResponseEntity<List<SprintDTO>> trouverParProjet(
            @PathVariable Long projetId) {
        return ResponseEntity.ok(sprintService.trouverParProjet(projetId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SprintDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody SprintDTO dto) {
        return ResponseEntity.ok(sprintService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        sprintService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}