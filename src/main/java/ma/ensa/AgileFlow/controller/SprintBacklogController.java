package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.SprintBacklogDTO;
import ma.ensa.AgileFlow.service.SprintBacklogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprint-backlogs")
@RequiredArgsConstructor
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    @PostMapping
    public ResponseEntity<SprintBacklogDTO> creer(
            @Valid @RequestBody SprintBacklogDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sprintBacklogService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<SprintBacklogDTO>> trouverTous() {
        return ResponseEntity.ok(sprintBacklogService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SprintBacklogDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(sprintBacklogService.trouverParId(id));
    }

    @GetMapping("/sprint/{sprintId}")
    public ResponseEntity<SprintBacklogDTO> trouverParSprint(
            @PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintBacklogService.trouverParSprint(sprintId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SprintBacklogDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody SprintBacklogDTO dto) {
        return ResponseEntity.ok(sprintBacklogService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        sprintBacklogService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}