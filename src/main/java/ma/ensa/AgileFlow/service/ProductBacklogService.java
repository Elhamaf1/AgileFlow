package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.ProductBacklogDTO;
import ma.ensa.AgileFlow.entity.ProductBacklog;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.mapper.ProductBacklogMapper;
import ma.ensa.AgileFlow.repository.ProductBacklogRepository;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductBacklogService {

    private final ProductBacklogRepository productBacklogRepository;
    private final ProjetRepository projetRepository;
    private final ProductBacklogMapper productBacklogMapper;

    public ProductBacklogDTO creer(ProductBacklogDTO dto) {

        if (productBacklogRepository.existsByProjetId(dto.getProjetId())) {
            throw new IllegalStateException("Ce projet possède déjà un Product Backlog");
        }

        Projet projet = projetRepository.findById(dto.getProjetId())
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        ProductBacklog backlog = productBacklogMapper.toEntity(dto);
        backlog.setProjet(projet);

        return productBacklogMapper.toDTO(productBacklogRepository.save(backlog));
    }

    @Transactional(readOnly = true)
    public ProductBacklogDTO trouverParId(Long id) {
        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        return productBacklogMapper.toDTO(backlog);
    }

    @Transactional(readOnly = true)
    public ProductBacklogDTO trouverParProjet(Long projetId) {
        ProductBacklog backlog = productBacklogRepository.findByProjetId(projetId)
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        return productBacklogMapper.toDTO(backlog);
    }

    @Transactional(readOnly = true)
    public List<ProductBacklogDTO> trouverTous() {
        return productBacklogRepository.findAll()
                .stream()
                .map(productBacklogMapper::toDTO)
                .toList();
    }

    public ProductBacklogDTO modifier(Long id, ProductBacklogDTO dto) {
        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        productBacklogMapper.updateEntity(dto, backlog);

        return productBacklogMapper.toDTO(productBacklogRepository.save(backlog));
    }

    public void supprimer(Long id) {
        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product Backlog introuvable"));

        productBacklogRepository.delete(backlog);
    }
}