package ma.ensa.AgileFlow.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogDTO {

    private Long id;

    @NotBlank(message = "Le nom du Product Backlog est obligatoire")
    @Size(min = 3, max = 100)
    private String nom;

    private LocalDate dateCreation;

    @NotNull(message = "Le projet est obligatoire")
    @Positive
    private Long projetId;
}