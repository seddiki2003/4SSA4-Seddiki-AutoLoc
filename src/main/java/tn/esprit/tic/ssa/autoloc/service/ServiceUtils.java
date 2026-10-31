package tn.esprit.tic.ssa.autoloc.service;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;

/**
 * Méthodes utilitaires communes aux services.
 */
final class ServiceUtils {

    private ServiceUtils() {
    }

    static <T> T findOrThrow(JpaRepository<T, Long> repository, Long id, String ressource) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(ressource, id));
    }

    static <T> T findOptional(JpaRepository<T, Long> repository, Long id, String ressource) {
        return id == null ? null : findOrThrow(repository, id, ressource);
    }

    static Long requireId(Long id, String ressource) {
        if (id == null) {
            throw new InvalidRequestException("L'identifiant de " + ressource + " est obligatoire pour la mise à jour");
        }
        return id;
    }

    static void checkExists(JpaRepository<?, Long> repository, Long id, String ressource) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(ressource, id);
        }
    }
}
