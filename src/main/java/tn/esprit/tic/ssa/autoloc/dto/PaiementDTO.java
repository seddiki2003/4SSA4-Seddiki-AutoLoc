package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.tic.ssa.autoloc.domain.ModePaiement;

/**
 * DTO d'echange pour l'entite Paiement.
 * Evite d'exposer l'entite JPA dans les requetes HTTP (rule sonar java:S4684 - mass assignment).
 */
@Schema(description = "Paiement - donnees d'entree/sortie")
public record PaiementDTO(

        @Schema(description = "Identifiant (ignore a la creation, obligatoire a la mise a jour)", example = "1")
        Long idPaiement,

        @PositiveOrZero(message = "Le montant ne peut pas etre negatif")
        @Schema(example = "300.00")
        BigDecimal montant,

        @Schema(example = "2026-01-20")
        LocalDate datePaiement,

        @Schema(example = "CARTE")
        ModePaiement modePaiement,

        @Schema(description = "Identifiant du/de la Contrat liee", example = "1")
        Long contratId
) {
}
