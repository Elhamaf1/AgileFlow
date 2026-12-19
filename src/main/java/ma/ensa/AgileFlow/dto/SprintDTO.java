package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.StatutSprint;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintDTO {

    private Long id;

    @NotBlank(message = "Le nom du Sprint est obligatoire")
    @Size(min = 2, max = 100)
    private String nom;

    @Size(max = 1000)
    private String objectif;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Le statut est obligatoire")
    private StatutSprint statut;

    @NotNull(message = "Le projet est obligatoire")
    @Positive
    private Long projetId;
}