package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO d'echange pour l'entite Agence.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Agence - donnees d'entree/sortie")
public record AgenceDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idAgence,

        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 100, message = "Le nom ne doit pas depasser 100 caracteres")
        @Schema(example = "AutoLoc Ariana")
        String nom,

        @NotBlank(message = "La ville est obligatoire")
        @Size(max = 60, message = "La ville ne doit pas depasser 60 caracteres")
        @Schema(example = "Ariana")
        String ville,

        @Size(max = 150, message = "L adresse ne doit pas depasser 150 caracteres")
        @Schema(example = "5 Rue de la Liberte")
        String adresse,

        @Size(max = 20, message = "Le telephone ne doit pas depasser 20 caracteres")
        @Schema(example = "71000111")
        String telephone
) {
}
