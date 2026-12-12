
package ma.ensa.AgileFlow.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import ma.ensa.AgileFlow.enums.RoleProjet;

@Getter
@Setter
public class AjouterMembreRequest {

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Email invalide")
    private String email;

    @NotNull(message = "Le rôle est obligatoire")
    private RoleProjet role;
}
