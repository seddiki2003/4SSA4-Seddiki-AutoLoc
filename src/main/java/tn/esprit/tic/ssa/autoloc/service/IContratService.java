package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import java.util.List;

public interface IContratService {
    List<Contrat> retrieveAll();
    Contrat add(Contrat entity);
    Contrat update(Contrat entity);
    Contrat retrieve(Long id);
    void remove(Long id);

    default List<Contrat> retrieveAllContrats() {
        return retrieveAll();
    }

    default Contrat addContrat(Contrat entity) {
        return add(entity);
    }

    default Contrat updateContrat(Contrat entity) {
        return update(entity);
    }

    default Contrat retrieveContrat(Long id) {
        return retrieve(id);
    }

    default void removeContrat(Long id) {
        remove(id);
    }
}
