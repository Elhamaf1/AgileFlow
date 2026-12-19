package ma.ensa.AgileFlow.dto;

import ma.ensa.AgileFlow.enums.RoleProjet;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembreProjetDTO {

    private Long id;

    @NotNull(message = "Le rôle est obligatoire")
    private RoleProjet role;

    private LocalDate dateAjout;

    @NotNull(message = "L'utilisateur est obligatoire")
    @Positive
    private Long utilisateurId;

    @NotNull(message = "Le projet est obligatoire")
    @Positive
    private Long projetId;
}