package ma.ensa.AgileFlow.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.ensa.AgileFlow.dto.TaskDTO;
import ma.ensa.AgileFlow.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDTO> creer(@Valid @RequestBody TaskDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.creer(dto));
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> trouverTous() {
        return ResponseEntity.ok(taskService.trouverTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> trouverParId(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.trouverParId(id));
    }

    @GetMapping("/user-story/{userStoryId}")
    public ResponseEntity<List<TaskDTO>> trouverParUserStory(
            @PathVariable Long userStoryId) {
        return ResponseEntity.ok(taskService.trouverParUserStory(userStoryId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody TaskDTO dto) {
        return ResponseEntity.ok(taskService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        taskService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}