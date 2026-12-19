package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.UserStoryDTO;
import ma.ensa.AgileFlow.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-stories")
@RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService userStoryService;

    @PostMapping
    public ResponseEntity<UserStoryDTO> creer(
            @Valid @RequestBody UserStoryDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userStoryService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<UserStoryDTO>> trouverTous() {
        return ResponseEntity.ok(userStoryService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserStoryDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(userStoryService.trouverParId(id));
    }

    @GetMapping("/epic/{epicId}")
    public ResponseEntity<List<UserStoryDTO>> trouverParEpic(
            @PathVariable Long epicId) {
        return ResponseEntity.ok(userStoryService.trouverParEpic(epicId));
    }

    @GetMapping("/sprint-backlog/{sprintBacklogId}")
    public ResponseEntity<List<UserStoryDTO>> trouverParSprintBacklog(
            @PathVariable Long sprintBacklogId) {
        return ResponseEntity.ok(
                userStoryService.trouverParSprintBacklog(sprintBacklogId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserStoryDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody UserStoryDTO dto) {
        return ResponseEntity.ok(userStoryService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        userStoryService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}