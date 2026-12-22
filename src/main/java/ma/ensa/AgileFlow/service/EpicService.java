package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.EpicDTO;
import ma.ensa.AgileFlow.entity.Epic;
import ma.ensa.AgileFlow.entity.ProductBacklog;
import ma.ensa.AgileFlow.mapper.EpicMapper;
import ma.ensa.AgileFlow.repository.EpicRepository;
import ma.ensa.AgileFlow.repository.ProductBacklogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper epicMapper;

    public EpicDTO creer(EpicDTO dto) {
        ProductBacklog backlog = productBacklogRepository.findById(dto.getProductBacklogId())
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        Epic epic = epicMapper.toEntity(dto);
        epic.setProductBacklog(backlog);

        return epicMapper.toDTO(epicRepository.save(epic));
    }

    @Transactional(readOnly = true)
    public EpicDTO trouverParId(Long id) {
        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Epic introuvable"));

        return epicMapper.toDTO(epic);
    }

    @Transactional(readOnly = true)
    public List<EpicDTO> trouverTous() {
        return epicRepository.findAll()
                .stream()
                .map(epicMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EpicDTO> trouverParProductBacklog(Long backlogId) {
        return epicRepository.findByProductBacklogId(backlogId)
                .stream()
                .map(epicMapper::toDTO)
                .toList();
    }

    public EpicDTO modifier(Long id, EpicDTO dto) {
        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Epic introuvable"));

        epicMapper.updateEntity(dto, epic);

        if (dto.getProductBacklogId() != null
                && !dto.getProductBacklogId().equals(epic.getProductBacklog().getId())) {

            ProductBacklog backlog = productBacklogRepository.findById(dto.getProductBacklogId())
                    .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

            epic.setProductBacklog(backlog);
        }

        return epicMapper.toDTO(epicRepository.save(epic));
    }

    public void supprimer(Long id) {
        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Epic introuvable"));

        epicRepository.delete(epic);
    }
}