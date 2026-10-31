package tn.esprit.tic.ssa.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO d'échange pour l'entité Client.
 */
@Schema(description = "Client de l'agence")
public record ClientDTO(

        @Schema(description = "Identifiant (ignoré à la création, obligatoire à la mise à jour)", example = "1")
        Long idClient,

        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
        @Pattern(regexp = ValidationPatterns.NOM, message = "Le nom " + ValidationPatterns.NOM_MESSAGE)
        @Schema(example = "Ben Salah")
        String nom,

        @NotBlank(message = "Le prénom est obligatoire")
        @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères")
        @Pattern(regexp = ValidationPatterns.NOM, message = "Le prénom " + ValidationPatterns.NOM_MESSAGE)
        @Schema(example = "Med Amine")
        String prenom,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Le format de l'email est invalide")
        @Size(max = 100, message = "L'email ne doit pas dépasser 100 caractères")
        @Schema(example = "med.amine@esprit.tn")
        String email,

        @NotBlank(message = "Le téléphone est obligatoire")
        @Pattern(regexp = ValidationPatterns.TELEPHONE, message = ValidationPatterns.TELEPHONE_MESSAGE)
        @Schema(example = "20123456")
        String telephone,

        @NotBlank(message = "Le numéro de permis est obligatoire")
        @Size(min = 5, max = 30, message = "Le numéro de permis doit contenir entre 5 et 30 caractères")
        @Schema(example = "TN-998877")
        String numPermis,

        @PastOrPresent(message = "La date d'inscription ne peut pas être dans le futur")
        @Schema(description = "Date d'inscription (aujourd'hui par défaut)", example = "2026-10-17")
        LocalDate dateInscription
) {
}
