package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.SprintBacklogDTO;
import ma.ensa.AgileFlow.entity.Sprint;
import ma.ensa.AgileFlow.entity.SprintBacklog;
import ma.ensa.AgileFlow.mapper.SprintBacklogMapper;
import ma.ensa.AgileFlow.repository.SprintBacklogRepository;
import ma.ensa.AgileFlow.repository.SprintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintBacklogService {

    private final SprintBacklogRepository sprintBacklogRepository;
    private final SprintRepository sprintRepository;
    private final SprintBacklogMapper sprintBacklogMapper;

    public SprintBacklogDTO creer(SprintBacklogDTO dto) {

        Sprint sprint = sprintRepository.findById(dto.getSprintId())
                .orElseThrow(() -> new EntityNotFoundException("Sprint introuvable"));

        if (sprintBacklogRepository.findBySprintId(dto.getSprintId()).isPresent()) {
            throw new IllegalStateException("Ce Sprint possède déjà un Sprint Backlog");
        }

        SprintBacklog backlog = sprintBacklogMapper.toEntity(dto);
        backlog.setSprint(sprint);

        return sprintBacklogMapper.toDTO(sprintBacklogRepository.save(backlog));
    }

    @Transactional(readOnly = true)
    public SprintBacklogDTO trouverParId(Long id) {
        SprintBacklog backlog = sprintBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

        return sprintBacklogMapper.toDTO(backlog);
    }

    @Transactional(readOnly = true)
    public SprintBacklogDTO trouverParSprint(Long sprintId) {
        SprintBacklog backlog = sprintBacklogRepository.findBySprintId(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

        return sprintBacklogMapper.toDTO(backlog);
    }

    @Transactional(readOnly = true)
    public List<SprintBacklogDTO> trouverTous() {
        return sprintBacklogRepository.findAll()
                .stream()
                .map(sprintBacklogMapper::toDTO)
                .toList();
    }

    public SprintBacklogDTO modifier(Long id, SprintBacklogDTO dto) {
        SprintBacklog backlog = sprintBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

        sprintBacklogMapper.updateEntity(dto, backlog);

        return sprintBacklogMapper.toDTO(sprintBacklogRepository.save(backlog));
    }

    public void supprimer(Long id) {
        SprintBacklog backlog = sprintBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint Backlog introuvable"));

        sprintBacklogRepository.delete(backlog);
    }
}