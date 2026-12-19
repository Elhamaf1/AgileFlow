package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.StatutTask;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDTO {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 3, max = 100)
    private String titre;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Le statut est obligatoire")
    private StatutTask statut;

    private LocalDate dateCreation;

    @FutureOrPresent(message = "La date d'échéance doit être aujourd'hui ou dans le futur")
    private LocalDate dateEcheance;

    @NotNull(message = "La User Story est obligatoire")
    @Positive
    private Long userStoryId;
}