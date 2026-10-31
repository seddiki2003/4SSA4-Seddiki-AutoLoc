package tn.esprit.tic.ssa.autoloc.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Format unique des réponses d'erreur renvoyées par tous les contrôleurs.
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Schema(description = "Réponse d'erreur standard de l'API")
public record ErrorResponse(
        @Schema(example = "2026-10-31T11:00:00") LocalDateTime timestamp,
        @Schema(example = "400") int status,
        @Schema(example = "Bad Request") String error,
        @Schema(example = "Erreur de validation des données") String message,
        @Schema(example = "/client/add-client") String path,
        @Schema(description = "Détail des erreurs par champ") Map<String, String> erreurs
) {
}
