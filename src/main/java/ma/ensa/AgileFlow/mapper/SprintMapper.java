package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.SprintDTO;
import ma.ensa.AgileFlow.entity.Sprint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SprintMapper {

    @Mapping(target = "projetId", source = "projet.id")
    SprintDTO toDTO(Sprint sprint);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    Sprint toEntity(SprintDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    void updateEntity(SprintDTO dto, @MappingTarget Sprint sprint);
}