package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.TaskDTO;
import ma.ensa.AgileFlow.entity.Task;
import ma.ensa.AgileFlow.entity.UserStory;
import ma.ensa.AgileFlow.mapper.TaskMapper;
import ma.ensa.AgileFlow.repository.TaskRepository;
import ma.ensa.AgileFlow.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskMapper taskMapper;

    public TaskDTO creer(TaskDTO dto) {

        UserStory userStory = userStoryRepository.findById(dto.getUserStoryId())
                .orElseThrow(() -> new EntityNotFoundException("User Story introuvable"));

        Task task = taskMapper.toEntity(dto);
        task.setUserStory(userStory);

        return taskMapper.toDTO(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public TaskDTO trouverParId(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task introuvable"));

        return taskMapper.toDTO(task);
    }

    @Transactional(readOnly = true)
    public List<TaskDTO> trouverTous() {
        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskDTO> trouverParUserStory(Long userStoryId) {
        return taskRepository.findByUserStoryId(userStoryId)
                .stream()
                .map(taskMapper::toDTO)
                .toList();
    }

    public TaskDTO modifier(Long id, TaskDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task introuvable"));

        taskMapper.updateEntity(dto, task);

        if (dto.getUserStoryId() != null
                && !dto.getUserStoryId().equals(task.getUserStory().getId())) {

            UserStory userStory = userStoryRepository.findById(dto.getUserStoryId())
                    .orElseThrow(() -> new EntityNotFoundException("User Story introuvable"));

            task.setUserStory(userStory);
        }

        return taskMapper.toDTO(taskRepository.save(task));
    }

    public void supprimer(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task introuvable"));

        taskRepository.delete(task);
    }
}