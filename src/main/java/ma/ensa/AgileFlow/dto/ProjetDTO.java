package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.StatutProjet;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjetDTO {

    private Long id;

    @NotBlank(message = "Le nom du projet est obligatoire")
    @Size(min = 3, max = 100)
    private String nom;

    @Size(max = 1000)
    private String description;

    private LocalDate dateCreation;

    private StatutProjet statut;
}