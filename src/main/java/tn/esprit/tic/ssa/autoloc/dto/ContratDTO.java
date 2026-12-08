package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO d'echange pour l'entite Contrat.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Contrat - donnees d'entree/sortie")
public record ContratDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idContrat,

        @Schema(example = "2026-01-15")
        LocalDate dateSignature,

        @PositiveOrZero(message = "Le montant total ne peut pas etre negatif")
        @Schema(example = "1200.00")
        BigDecimal montantTotal,

        @Schema(example = "true")
        boolean valide,

        @Schema(description = "Identifiant du/de la Reservation liee", example = "1")
        Long reservationId
) {
}
