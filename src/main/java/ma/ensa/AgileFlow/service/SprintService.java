package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.SprintDTO;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.entity.Sprint;
import ma.ensa.AgileFlow.enums.StatutSprint;
import ma.ensa.AgileFlow.mapper.SprintMapper;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import ma.ensa.AgileFlow.repository.SprintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintService {

    private final SprintRepository sprintRepository;
    private final ProjetRepository projetRepository;
    private final SprintMapper sprintMapper;

    public SprintDTO creer(SprintDTO dto) {

        if (dto.getDateDebut() == null || dto.getDateFin() == null) {
            throw new IllegalArgumentException("Les dates du Sprint sont obligatoires");
        }

        if (dto.getDateDebut().isAfter(dto.getDateFin())) {
            throw new IllegalArgumentException("La date de début doit précéder la date de fin");
        }

        Projet projet = projetRepository.findById(dto.getProjetId())
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        Sprint sprint = sprintMapper.toEntity(dto);
        sprint.setProjet(projet);
        sprint.setStatut(StatutSprint.PLANIFIE);

        return sprintMapper.toDTO(sprintRepository.save(sprint));
    }

    @Transactional(readOnly = true)
    public SprintDTO trouverParId(Long id) {
        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint introuvable"));

        return sprintMapper.toDTO(sprint);
    }

    @Transactional(readOnly = true)
    public List<SprintDTO> trouverParProjet(Long projetId) {
        return sprintRepository.findByProjetIdOrderByDateDebutAsc(projetId)
                .stream()
                .map(sprintMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SprintDTO> trouverTous() {
        return sprintRepository.findAll()
                .stream()
                .map(sprintMapper::toDTO)
                .toList();
    }

    public SprintDTO modifier(Long id, SprintDTO dto) {
        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint introuvable"));

        if (dto.getDateDebut() == null || dto.getDateFin() == null) {
            throw new IllegalArgumentException("Les dates du Sprint sont obligatoires");
        }

        if (dto.getDateDebut().isAfter(dto.getDateFin())) {
            throw new IllegalArgumentException("La date de début doit précéder la date de fin");
        }

        sprintMapper.updateEntity(dto, sprint);

        return sprintMapper.toDTO(sprintRepository.save(sprint));
    }

    public void supprimer(Long id) {
        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint introuvable"));

        sprintRepository.delete(sprint);
    }
}