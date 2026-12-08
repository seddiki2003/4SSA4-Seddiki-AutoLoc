package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * DTO d'echange pour l'entite Maintenance.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Maintenance - donnees d'entree/sortie")
public record MaintenanceDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idMaintenance,

        @Schema(example = "2026-02-01")
        LocalDate dateDebut,

        @Schema(example = "2026-02-05")
        LocalDate dateFin,

        @Size(max = 255, message = "La description ne doit pas depasser 255 caracteres")
        @Schema(example = "Vidange")
        String description,

        @Schema(description = "Identifiant du/de la Vehicule liee", example = "1")
        Long vehiculeId
) {
}
