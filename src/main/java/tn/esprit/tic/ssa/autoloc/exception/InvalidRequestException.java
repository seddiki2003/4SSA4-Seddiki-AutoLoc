package tn.esprit.tic.ssa.autoloc.exception;

/**
 * Levée pour une requête syntaxiquement correcte mais incohérente : réponse HTTP 400.
 */
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }
}
