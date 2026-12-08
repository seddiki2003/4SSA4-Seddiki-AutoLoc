package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import tn.esprit.tic.ssa.autoloc.domain.RoleEmploye;

/**
 * DTO d'echange pour l'entite Employe.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Employe - donnees d'entree/sortie")
public record EmployeDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idEmploye,

        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 50, message = "Le nom ne doit pas depasser 50 caracteres")
        @Schema(example = "Trabelsi")
        String nom,

        @NotBlank(message = "Le prenom est obligatoire")
        @Size(max = 50, message = "Le prenom ne doit pas depasser 50 caracteres")
        @Schema(example = "Sami")
        String prenom,

        @Schema(example = "AGENT")
        RoleEmploye role,

        @Schema(description = "Identifiant du/de la Agence liee", example = "1")
        Long agenceId
) {
}
