package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.SprintBacklogDTO;
import ma.ensa.AgileFlow.entity.SprintBacklog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SprintBacklogMapper {

    @Mapping(target = "sprintId", source = "sprint.id")
    SprintBacklogDTO toDTO(SprintBacklog sprintBacklog);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sprint", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    SprintBacklog toEntity(SprintBacklogDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "sprint", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    void updateEntity(SprintBacklogDTO dto, @MappingTarget SprintBacklog sprintBacklog);
}