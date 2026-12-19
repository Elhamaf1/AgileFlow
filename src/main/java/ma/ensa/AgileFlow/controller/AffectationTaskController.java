
package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.AffectationTaskDTO;
import ma.ensa.AgileFlow.service.AffectationTaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
public class AffectationTaskController {

    private final AffectationTaskService affectationTaskService;

    @PostMapping
    public ResponseEntity<AffectationTaskDTO> affecter(
            @Valid @RequestBody AffectationTaskDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(affectationTaskService.affecter(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AffectationTaskDTO> trouverParId(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                affectationTaskService.trouverParId(id));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<AffectationTaskDTO>> trouverParTask(
            @PathVariable Long taskId) {
        return ResponseEntity.ok(
                affectationTaskService.trouverParTask(taskId));
    }

    @GetMapping("/developpeur/{developpeurId}")
    public ResponseEntity<List<AffectationTaskDTO>> trouverParDeveloppeur(
            @PathVariable Long developpeurId) {
        return ResponseEntity.ok(
                affectationTaskService.trouverParDeveloppeur(developpeurId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        affectationTaskService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
