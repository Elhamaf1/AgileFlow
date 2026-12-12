package ma.ensa.AgileFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.ensa.AgileFlow.enums.RoleProjet;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MembreProjetDTO {

    private Long id;
    private UtilisateurDTO utilisateur;
    private RoleProjet role;
}
