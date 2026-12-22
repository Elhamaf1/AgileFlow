package ma.ensa.AgileFlow.service;

import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.entity.Utilisateur;
import ma.ensa.AgileFlow.mapper.UtilisateurMapper;
import ma.ensa.AgileFlow.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    @Transactional(readOnly = true)
    public UtilisateurDTO trouverParId(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable"));

        return utilisateurMapper.toDTO(utilisateur);
    }

    @Transactional(readOnly = true)
    public UtilisateurDTO trouverParEmail(String email) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable"));

        return utilisateurMapper.toDTO(utilisateur);
    }

    @Transactional(readOnly = true)
    public List<UtilisateurDTO> trouverTous() {
        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toDTO)
                .toList();
    }

    public UtilisateurDTO modifier(Long id, UtilisateurDTO dto) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Utilisateur introuvable"));

        utilisateurMapper.updateEntity(dto, utilisateur);

        return utilisateurMapper.toDTO(utilisateurRepository.save(utilisateur));
    }

    public void supprimer(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Utilisateur introuvable"));

        utilisateurRepository.delete(utilisateur);
    }
}