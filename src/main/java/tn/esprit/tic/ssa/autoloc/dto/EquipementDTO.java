package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO d'echange pour l'entite Equipement.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Equipement - donnees d'entree/sortie")
public record EquipementDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idEquipement,

        @NotBlank(message = "Le libelle est obligatoire")
        @Size(max = 80, message = "Le libelle ne doit pas depasser 80 caracteres")
        @Schema(example = "GPS")
        String libelle
) {
}
