package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.ProductBacklogDTO;
import ma.ensa.AgileFlow.service.ProductBacklogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final ProductBacklogService productBacklogService;

    @PostMapping
    public ResponseEntity<ProductBacklogDTO> creer(
            @Valid @RequestBody ProductBacklogDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productBacklogService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProductBacklogDTO>> trouverTous() {
        return ResponseEntity.ok(productBacklogService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductBacklogDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(productBacklogService.trouverParId(id));
    }

    @GetMapping("/projet/{projetId}")
    public ResponseEntity<ProductBacklogDTO> trouverParProjet(
            @PathVariable Long projetId) {
        return ResponseEntity.ok(productBacklogService.trouverParProjet(projetId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductBacklogDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody ProductBacklogDTO dto) {
        return ResponseEntity.ok(productBacklogService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        productBacklogService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}