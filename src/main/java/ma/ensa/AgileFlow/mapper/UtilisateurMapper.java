package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.UtilisateurDTO;
import ma.ensa.AgileFlow.entity.Utilisateur;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {

    UtilisateurDTO toDTO(Utilisateur utilisateur);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "motDePasse", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "membreProjets", ignore = true)
    Utilisateur toEntity(UtilisateurDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "motDePasse", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "membreProjets", ignore = true)
    void updateEntity(UtilisateurDTO dto, @MappingTarget Utilisateur utilisateur);
}