package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de restitution d'un contrat arrivant à échéance (traitement planifié).
 */
@Schema(description = "Contrat dont la location se termine dans les 48 heures")
public record ContratEcheanceDTO(

        @Schema(description = "Identifiant du contrat", example = "12")
        Long idContrat,

        @Schema(description = "Identifiant de la réservation associée", example = "34")
        Long idReservation,

        @Schema(description = "Date de fin de la location", example = "2026-12-01")
        LocalDate dateFin,

        @Schema(description = "Montant total du contrat", example = "450.00")
        BigDecimal montantTotal,

        @Schema(description = "Client concerné", example = "Seddiki Med Amine")
        String client,

        @Schema(description = "Immatriculation du véhicule loué", example = "123 TU 4567")
        String immatriculation
) {
}
