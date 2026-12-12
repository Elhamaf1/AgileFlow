
package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.AjouterMembreRequest;
import ma.ensa.AgileFlow.dto.MembreProjetDTO;
import ma.ensa.AgileFlow.enums.RoleProjet;
import ma.ensa.AgileFlow.service.MembreProjetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets/{projetId}/membres")
@RequiredArgsConstructor
public class MembreProjetController {

    private final MembreProjetService membreProjetService;

    // Ajouter un membre
    @PostMapping
    public ResponseEntity<MembreProjetDTO> ajouterMembre(
            @PathVariable Long projetId,
            @Valid @RequestBody AjouterMembreRequest request,
            @RequestParam Long demandeurId) {

        MembreProjetDTO membre = membreProjetService.ajouterMembre(
                projetId, request, demandeurId
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(membre);
    }

    // Afficher les membres d'un projet
    @GetMapping
    public ResponseEntity<List<MembreProjetDTO>> listerMembres(
            @PathVariable Long projetId) {

        return ResponseEntity.ok(
                membreProjetService.listerMembres(projetId)
        );
    }

    // Supprimer un membre
    @DeleteMapping("/{membreId}")
    public ResponseEntity<Void> supprimerMembre(
            @PathVariable Long projetId,
            @PathVariable Long membreId,
            @RequestParam Long demandeurId) {

        membreProjetService.supprimerMembre(
                projetId, membreId, demandeurId
        );

        return ResponseEntity.noContent().build();
    }

    // Changer le rôle d'un membre
    @PutMapping("/{membreId}/role")
    public ResponseEntity<MembreProjetDTO> changerRole(
            @PathVariable Long projetId,
            @PathVariable Long membreId,
            @RequestParam RoleProjet nouveauRole,
            @RequestParam Long demandeurId) {

        return ResponseEntity.ok(
                membreProjetService.changerRole(
                        projetId, membreId, nouveauRole, demandeurId
                )
        );
    }
}
