package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.ProductBacklogDTO;
import ma.ensa.AgileFlow.entity.ProductBacklog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductBacklogMapper {

    @Mapping(target = "projetId", source = "projet.id")
    ProductBacklogDTO toDTO(ProductBacklog productBacklog);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "epics", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    ProductBacklog toEntity(ProductBacklogDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "epics", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    void updateEntity(ProductBacklogDTO dto, @MappingTarget ProductBacklog productBacklog);
}