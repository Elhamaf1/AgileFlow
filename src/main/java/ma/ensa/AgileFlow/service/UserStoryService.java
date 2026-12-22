package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.UserStoryDTO;
import ma.ensa.AgileFlow.entity.Epic;
import ma.ensa.AgileFlow.entity.ProductBacklog;
import ma.ensa.AgileFlow.entity.SprintBacklog;
import ma.ensa.AgileFlow.entity.UserStory;
import ma.ensa.AgileFlow.mapper.UserStoryMapper;
import ma.ensa.AgileFlow.repository.EpicRepository;
import ma.ensa.AgileFlow.repository.ProductBacklogRepository;
import ma.ensa.AgileFlow.repository.SprintBacklogRepository;
import ma.ensa.AgileFlow.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicRepository epicRepository;
    private final SprintBacklogRepository sprintBacklogRepository;
    private final UserStoryMapper userStoryMapper;

    public UserStoryDTO creer(UserStoryDTO dto) {

        ProductBacklog backlog = productBacklogRepository.findById(dto.getProductBacklogId())
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        UserStory userStory = userStoryMapper.toEntity(dto);
        userStory.setProductBacklog(backlog);

        if (dto.getEpicId() != null) {
            Epic epic = epicRepository.findById(dto.getEpicId())
                    .orElseThrow(() -> new EntityNotFoundException("Epic introuvable"));

            if (!epic.getProductBacklog().getId().equals(backlog.getId())) {
                throw new IllegalStateException("L'Epic n'appartient pas à ce Product Backlog");
            }

            userStory.setEpic(epic);
        }

        if (dto.getSprintBacklogId() != null) {
            SprintBacklog sprintBacklog = sprintBacklogRepository.findById(dto.getSprintBacklogId())
                    .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

            userStory.setSprintBacklog(sprintBacklog);
        }

        return userStoryMapper.toDTO(userStoryRepository.save(userStory));
    }

    @Transactional(readOnly = true)
    public UserStoryDTO trouverParId(Long id) {
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User Story introuvable"));

        return userStoryMapper.toDTO(userStory);
    }

    @Transactional(readOnly = true)
    public List<UserStoryDTO> trouverTous() {
        return userStoryRepository.findAll()
                .stream()
                .map(userStoryMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserStoryDTO> trouverParEpic(Long epicId) {
        return userStoryRepository.findByEpicId(epicId)
                .stream()
                .map(userStoryMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserStoryDTO> trouverParSprintBacklog(Long sprintBacklogId) {
        return userStoryRepository.findBySprintBacklogId(sprintBacklogId)
                .stream()
                .map(userStoryMapper::toDTO)
                .toList();
    }

    public UserStoryDTO modifier(Long id, UserStoryDTO dto) {
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User Story introuvable"));

        userStoryMapper.updateEntity(dto, userStory);

        if (dto.getEpicId() != null) {
            Epic epic = epicRepository.findById(dto.getEpicId())
                    .orElseThrow(() -> new EntityNotFoundException("Epic introuvable"));

            if (!epic.getProductBacklog().getId()
                    .equals(userStory.getProductBacklog().getId())) {
                throw new IllegalStateException("L'Epic n'appartient pas au Product Backlog");
            }

            userStory.setEpic(epic);
        } else {
            userStory.setEpic(null);
        }

        if (dto.getSprintBacklogId() != null) {
            SprintBacklog sprintBacklog = sprintBacklogRepository.findById(dto.getSprintBacklogId())
                    .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

            userStory.setSprintBacklog(sprintBacklog);
        } else {
            userStory.setSprintBacklog(null);
        }

        return userStoryMapper.toDTO(userStoryRepository.save(userStory));
    }

    public void supprimer(Long id) {
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User Story introuvable"));

        userStoryRepository.delete(userStory);
    }
}