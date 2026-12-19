package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.StatutEpic;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicDTO {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 3, max = 100)
    private String titre;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Le statut est obligatoire")
    private StatutEpic statut;

    @NotNull(message = "Le Product Backlog est obligatoire")
    @Positive
    private Long productBacklogId;
}