package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import java.util.List;

public interface IPaiementService {
    List<Paiement> retrieveAll();
    Paiement add(Paiement entity);
    Paiement update(Paiement entity);
    Paiement retrieve(Long id);
    void remove(Long id);

    default List<Paiement> retrieveAllPaiements() {
        return retrieveAll();
    }

    default Paiement addPaiement(Paiement entity) {
        return add(entity);
    }

    default Paiement updatePaiement(Paiement entity) {
        return update(entity);
    }

    default Paiement retrievePaiement(Long id) {
        return retrieve(id);
    }

    default void removePaiement(Long id) {
        remove(id);
    }
}
