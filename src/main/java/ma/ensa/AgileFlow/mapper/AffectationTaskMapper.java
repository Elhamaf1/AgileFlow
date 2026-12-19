package ma.ensa.AgileFlow.mapper;

import ma.ensa.AgileFlow.dto.AffectationTaskDTO;
import ma.ensa.AgileFlow.entity.AffectationTask;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AffectationTaskMapper {

    @Mapping(target = "taskId", source = "task.id")
    @Mapping(target = "developpeurId", source = "developpeur.id")
    AffectationTaskDTO toDTO(AffectationTask affectationTask);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "task", ignore = true)
    @Mapping(target = "developpeur", ignore = true)
    AffectationTask toEntity(AffectationTaskDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateAffectation", ignore = true)
    @Mapping(target = "task", ignore = true)
    @Mapping(target = "developpeur", ignore = true)
    void updateEntity(AffectationTaskDTO dto, @MappingTarget AffectationTask affectationTask);
}