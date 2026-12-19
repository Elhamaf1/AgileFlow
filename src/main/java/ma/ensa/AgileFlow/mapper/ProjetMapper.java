package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.ProjetDTO;
import ma.ensa.AgileFlow.entity.Projet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProjetMapper {

    ProjetDTO toDTO(Projet projet);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "membres", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "sprints", ignore = true)
    Projet toEntity(ProjetDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "membres", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "sprints", ignore = true)
    void updateEntity(ProjetDTO dto, @MappingTarget Projet projet);
}