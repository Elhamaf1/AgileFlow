package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.ProjetDTO;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.enums.StatutProjet;
import ma.ensa.AgileFlow.mapper.ProjetMapper;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetMapper projetMapper;

    public ProjetDTO creer(ProjetDTO dto) {
        if (projetRepository.existsByNom(dto.getNom())) {
            throw new IllegalStateException("Un projet avec ce nom existe déjà");
        }

        Projet projet = projetMapper.toEntity(dto);
        projet.setStatut(StatutProjet.ACTIF);

        return projetMapper.toDTO(projetRepository.save(projet));
    }

    @Transactional(readOnly = true)
    public ProjetDTO trouverParId(Long id) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        return projetMapper.toDTO(projet);
    }

    @Transactional(readOnly = true)
    public List<ProjetDTO> trouverTous() {
        return projetRepository.findAll()
                .stream()
                .map(projetMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProjetDTO> trouverParStatut(StatutProjet statut) {
        return projetRepository.findByStatut(statut)
                .stream()
                .map(projetMapper::toDTO)
                .toList();
    }

    public ProjetDTO modifier(Long id, ProjetDTO dto) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        if (!projet.getNom().equals(dto.getNom())
                && projetRepository.existsByNom(dto.getNom())) {
            throw new IllegalStateException("Ce nom de projet existe déjà");
        }

        projetMapper.updateEntity(dto, projet);

        return projetMapper.toDTO(projetRepository.save(projet));
    }

    public void supprimer(Long id) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        projetRepository.delete(projet);
    }
}