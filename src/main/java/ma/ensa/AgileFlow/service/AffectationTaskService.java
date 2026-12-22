package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.AffectationTaskDTO;
import ma.ensa.AgileFlow.entity.AffectationTask;
import ma.ensa.AgileFlow.entity.MembreProjet;
import ma.ensa.AgileFlow.entity.Task;
import ma.ensa.AgileFlow.enums.RoleProjet;
import ma.ensa.AgileFlow.mapper.AffectationTaskMapper;
import ma.ensa.AgileFlow.repository.AffectationTaskRepository;
import ma.ensa.AgileFlow.repository.MembreProjetRepository;
import ma.ensa.AgileFlow.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationTaskService {

    private final AffectationTaskRepository affectationTaskRepository;
    private final TaskRepository taskRepository;
    private final MembreProjetRepository membreProjetRepository;
    private final AffectationTaskMapper affectationTaskMapper;

    public AffectationTaskDTO affecter(AffectationTaskDTO dto) {

        Task task = taskRepository.findById(dto.getTaskId())
                .orElseThrow(() -> new EntityNotFoundException("Task introuvable"));

        MembreProjet developpeur = membreProjetRepository.findById(dto.getDeveloppeurId())
                .orElseThrow(() -> new EntityNotFoundException("Développeur introuvable"));

        if (developpeur.getRole() != RoleProjet.DEVELOPPEUR) {
            throw new IllegalStateException("Ce membre n'a pas le rôle DEVELOPPEUR");
        }

        if (!task.getUserStory().getProductBacklog().getProjet().getId()
                .equals(developpeur.getProjet().getId())) {
            throw new IllegalStateException("Le développeur n'appartient pas au projet de cette Task");
        }

        if (affectationTaskRepository.existsByTaskIdAndDeveloppeurId(
                dto.getTaskId(), dto.getDeveloppeurId())) {
            throw new IllegalStateException("Ce développeur est déjà affecté à cette Task");
        }

        AffectationTask affectation = affectationTaskMapper.toEntity(dto);
        affectation.setTask(task);
        affectation.setDeveloppeur(developpeur);

        return affectationTaskMapper.toDTO(
                affectationTaskRepository.save(affectation));
    }

    @Transactional(readOnly = true)
    public AffectationTaskDTO trouverParId(Long id) {
        AffectationTask affectation = affectationTaskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Affectation introuvable"));

        return affectationTaskMapper.toDTO(affectation);
    }

    @Transactional(readOnly = true)
    public List<AffectationTaskDTO> trouverParTask(Long taskId) {
        return affectationTaskRepository.findByTaskId(taskId)
                .stream()
                .map(affectationTaskMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AffectationTaskDTO> trouverParDeveloppeur(Long developpeurId) {
        return affectationTaskRepository.findByDeveloppeurId(developpeurId)
                .stream()
                .map(affectationTaskMapper::toDTO)
                .toList();
    }

    public void supprimer(Long id) {
        AffectationTask affectation = affectationTaskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Affectation introuvable"));

        affectationTaskRepository.delete(affectation);
    }
}