package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.TaskDTO;
import ma.ensa.AgileFlow.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(target = "userStoryId", source = "userStory.id")
    TaskDTO toDTO(Task task);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "affectations", ignore = true)
    Task toEntity(TaskDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "userStory", ignore = true)
    @Mapping(target = "affectations", ignore = true)
    void updateEntity(TaskDTO dto, @MappingTarget Task task);
}