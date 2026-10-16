package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Agence;
import java.util.List;

public interface IAgenceService {
    List<Agence> retrieveAll();
    Agence add(Agence entity);
    Agence update(Agence entity);
    Agence retrieve(Long id);
    void remove(Long id);

    default List<Agence> retrieveAllAgences() {
        return retrieveAll();
    }

    default Agence addAgence(Agence entity) {
        return add(entity);
    }

    default Agence updateAgence(Agence entity) {
        return update(entity);
    }

    default Agence retrieveAgence(Long id) {
        return retrieve(id);
    }

    default void removeAgence(Long id) {
        remove(id);
    }
}
