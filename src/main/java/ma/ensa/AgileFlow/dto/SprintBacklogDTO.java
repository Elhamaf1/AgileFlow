package ma.ensa.AgileFlow.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintBacklogDTO {

    private Long id;

    private LocalDate dateCreation;

    @NotNull(message = "Le Sprint est obligatoire")
    @Positive
    private Long sprintId;
}