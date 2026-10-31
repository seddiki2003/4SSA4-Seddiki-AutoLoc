package tn.esprit.tic.ssa.autoloc.exception;

/**
 * Levée lorsqu'une ressource demandée (ou référencée) n'existe pas : réponse HTTP 404.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String ressource, Object id) {
        super(ressource + " introuvable avec l'identifiant : " + id);
    }
}
