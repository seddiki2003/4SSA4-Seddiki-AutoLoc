package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;

/**
 * DTO d'echange pour l'entite Reservation.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Reservation - donnees d'entree/sortie")
public record ReservationDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idReservation,

        @Schema(example = "2026-03-01")
        LocalDate dateDebut,

        @Schema(example = "2026-03-07")
        LocalDate dateFin,

        @Schema(example = "CONFIRMEE")
        StatutReservation statut,

        @Schema(description = "Identifiant du/de la Vehicule liee", example = "1")
        Long vehiculeId,

        @Schema(description = "Identifiant du/de la Client liee", example = "1")
        Long clientId
) {
}
