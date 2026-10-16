package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import java.util.List;

public interface IEquipementService {
    List<Equipement> retrieveAll();
    Equipement add(Equipement entity);
    Equipement update(Equipement entity);
    Equipement retrieve(Long id);
    void remove(Long id);

    default List<Equipement> retrieveAllEquipements() {
        return retrieveAll();
    }

    default Equipement addEquipement(Equipement entity) {
        return add(entity);
    }

    default Equipement updateEquipement(Equipement entity) {
        return update(entity);
    }

    default Equipement retrieveEquipement(Long id) {
        return retrieve(id);
    }

    default void removeEquipement(Long id) {
        remove(id);
    }
}
