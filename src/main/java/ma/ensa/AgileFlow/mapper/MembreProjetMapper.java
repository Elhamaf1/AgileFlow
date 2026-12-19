package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.MembreProjetDTO;
import ma.ensa.AgileFlow.entity.MembreProjet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MembreProjetMapper {

    @Mapping(target = "utilisateurId", source = "utilisateur.id")
    @Mapping(target = "projetId", source = "projet.id")
    MembreProjetDTO toDTO(MembreProjet membreProjet);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "utilisateur", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "affectations", ignore = true)
    MembreProjet toEntity(MembreProjetDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateAjout", ignore = true)
    @Mapping(target = "utilisateur", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "affectations", ignore = true)
    void updateEntity(MembreProjetDTO dto, @MappingTarget MembreProjet membreProjet);
}