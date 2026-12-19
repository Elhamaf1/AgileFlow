package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.EpicDTO;
import ma.ensa.AgileFlow.entity.Epic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EpicMapper {

    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    EpicDTO toDTO(Epic epic);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    Epic toEntity(EpicDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    void updateEntity(EpicDTO dto, @MappingTarget Epic epic);
}