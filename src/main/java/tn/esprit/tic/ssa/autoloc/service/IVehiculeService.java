package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAll();
    Vehicule add(Vehicule entity);
    Vehicule update(Vehicule entity);
    Vehicule retrieve(Long id);
    void remove(Long id);

    default List<Vehicule> retrieveAllVehicules() {
        return retrieveAll();
    }

    default Vehicule addVehicule(Vehicule entity) {
        return add(entity);
    }

    default Vehicule updateVehicule(Vehicule entity) {
        return update(entity);
    }

    default Vehicule retrieveVehicule(Long id) {
        return retrieve(id);
    }

    default void removeVehicule(Long id) {
        remove(id);
    }
}
