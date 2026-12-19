package ma.ensa.AgileFlow.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectationTaskDTO {

    private Long id;

    private LocalDate dateAffectation;

    @NotNull(message = "La tâche est obligatoire")
    @Positive
    private Long taskId;

    @NotNull(message = "Le développeur est obligatoire")
    @Positive
    private Long developpeurId;
}