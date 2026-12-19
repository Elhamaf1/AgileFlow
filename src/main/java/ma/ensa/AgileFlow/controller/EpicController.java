package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.EpicDTO;
import ma.ensa.AgileFlow.service.EpicService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epics")
@RequiredArgsConstructor
public class EpicController {

    private final EpicService epicService;

    @PostMapping
    public ResponseEntity<EpicDTO> creer(@Valid @RequestBody EpicDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(epicService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<EpicDTO>> trouverTous() {
        return ResponseEntity.ok(epicService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EpicDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(epicService.trouverParId(id));
    }

    @GetMapping("/product-backlog/{backlogId}")
    public ResponseEntity<List<EpicDTO>> trouverParProductBacklog(
            @PathVariable Long backlogId) {
        return ResponseEntity.ok(epicService.trouverParProductBacklog(backlogId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EpicDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody EpicDTO dto) {
        return ResponseEntity.ok(epicService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        epicService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}