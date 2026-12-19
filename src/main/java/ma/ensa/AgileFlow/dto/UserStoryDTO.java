package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.Priorite;
import ma.ensa.AgileFlow.enums.StatutUserStory;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryDTO {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 3, max = 150)
    private String titre;

    @Size(max = 2000)
    private String description;

    @NotBlank(message = "Les critères d'acceptation sont obligatoires")
    @Size(max = 2000)
    private String criteresAcceptation;

    @NotNull(message = "La priorité est obligatoire")
    private Priorite priorite;

    @NotNull(message = "Les Story Points sont obligatoires")
    @Min(value = 1, message = "Les Story Points doivent être au minimum 1")
    @Max(value = 100, message = "Les Story Points ne peuvent pas dépasser 100")
    private Integer storyPoints;

    @NotNull(message = "Le statut est obligatoire")
    private StatutUserStory statut;

    @NotNull(message = "Le Product Backlog est obligatoire")
    @Positive
    private Long productBacklogId;

    @Positive
    private Long epicId;

    @Positive
    private Long sprintBacklogId;
}