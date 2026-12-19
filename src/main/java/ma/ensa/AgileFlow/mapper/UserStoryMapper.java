package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.UserStoryDTO;
import ma.ensa.AgileFlow.entity.UserStory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserStoryMapper {

    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    @Mapping(target = "epicId", source = "epic.id")
    @Mapping(target = "sprintBacklogId", source = "sprintBacklog.id")
    UserStoryDTO toDTO(UserStory userStory);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "epic", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    UserStory toEntity(UserStoryDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "epic", ignore = true)
    @Mapping(target = "sprintBacklog", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    void updateEntity(UserStoryDTO dto, @MappingTarget UserStory userStory);
}