package ma.ensa.AgileFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.ensa.AgileFlow.enums.StatutProjet;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDTO {

    private Long id;
    private String nom;
    private String description;
    private StatutProjet statut;
}
