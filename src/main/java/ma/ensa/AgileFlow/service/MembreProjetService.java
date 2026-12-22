package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.MembreProjetDTO;
import ma.ensa.AgileFlow.entity.MembreProjet;
import ma.ensa.AgileFlow.entity.Projet;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.mapper.MembreProjetMapper;
import ma.ensa.AgileFlow.repository.MembreProjetRepository;
import ma.ensa.AgileFlow.repository.ProjetRepository;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MembreProjetService {

    private final MembreProjetRepository membreProjetRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ProjetRepository projetRepository;
    private final MembreProjetMapper membreProjetMapper;

    public MembreProjetDTO ajouter(MembreProjetDTO dto) {

        if (membreProjetRepository.existsByUtilisateurIdAndProjetId(
                dto.getUtilisateurId(), dto.getProjetId())) {
            throw new IllegalStateException("Cet utilisateur est déjà membre du projet");
        }

        Utilisateur utilisateur = utilisateurRepository.findById(dto.getUtilisateurId())
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable"));

        Projet projet = projetRepository.findById(dto.getProjetId())
                .orElseThrow(() -> new EntityNotFoundException("Projet introuvable"));

        MembreProjet membre = membreProjetMapper.toEntity(dto);
        membre.setUtilisateur(utilisateur);
        membre.setProjet(projet);
        membre.setDateAjout(LocalDate.now());

        return membreProjetMapper.toDTO(membreProjetRepository.save(membre));
    }

    @Transactional(readOnly = true)
    public MembreProjetDTO trouverParId(Long id) {
        MembreProjet membre = membreProjetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Membre introuvable"));

        return membreProjetMapper.toDTO(membre);
    }

    @Transactional(readOnly = true)
    public List<MembreProjetDTO> trouverParProjet(Long projetId) {
        return membreProjetRepository.findByProjetId(projetId)
                .stream()
                .map(membreProjetMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MembreProjetDTO> trouverParUtilisateur(Long utilisateurId) {
        return membreProjetRepository.findByUtilisateurId(utilisateurId)
                .stream()
                .map(membreProjetMapper::toDTO)
                .toList();
    }

    public MembreProjetDTO modifier(Long id, MembreProjetDTO dto) {
        MembreProjet membre = membreProjetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Membre introuvable"));

        membreProjetMapper.updateEntity(dto, membre);

        return membreProjetMapper.toDTO(membreProjetRepository.save(membre));
    }

    public void supprimer(Long id) {
        MembreProjet membre = membreProjetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Membre introuvable"));

        membreProjetRepository.delete(membre);
    }
}