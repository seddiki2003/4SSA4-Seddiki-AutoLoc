package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import tn.esprit.tic.ssa.autoloc.domain.CategorieVehicule;
import tn.esprit.tic.ssa.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO d'échange pour l'entité Vehicule.
 */
@Schema(description = "Véhicule du parc")
public record VehiculeDTO(

        @Schema(description = "Identifiant (ignoré à la création, obligatoire à la mise à jour)", example = "1")
        Long idVehicule,

        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = ValidationPatterns.IMMATRICULATION, message = ValidationPatterns.IMMATRICULATION_MESSAGE)
        @Schema(example = "123 TU 4567")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        @Size(max = 50, message = "La marque ne doit pas dépasser 50 caractères")
        @Schema(example = "Peugeot")
        String marque,

        @NotBlank(message = "Le modèle est obligatoire")
        @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères")
        @Schema(example = "208")
        String modele,

        @NotNull(message = "La catégorie est obligatoire (CITADINE, BERLINE, SUV ou UTILITAIRE)")
        @Schema(example = "CITADINE")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le tarif journalier doit être strictement positif")
        @Digits(integer = 8, fraction = 2, message = "Le tarif doit avoir au plus 8 chiffres et 2 décimales")
        @Schema(example = "90.00")
        BigDecimal tarifJournalier,

        @Schema(description = "Statut (DISPONIBLE par défaut)", example = "DISPONIBLE")
        StatutVehicule statut,

        @Positive(message = "L'identifiant de l'agence doit être positif")
        @Schema(example = "1")
        Long idAgence,

        @Schema(description = "Identifiants des équipements installés", example = "[1, 2]")
        List<@NotNull @Positive(message = "Les identifiants d'équipement doivent être positifs") Long> idEquipements,

        @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "AutoLoc Tunis Centre")
        String nomAgence
) {
}
