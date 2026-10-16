package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import java.util.List;

public interface IMaintenanceService {
    List<Maintenance> retrieveAll();
    Maintenance add(Maintenance entity);
    Maintenance update(Maintenance entity);
    Maintenance retrieve(Long id);
    void remove(Long id);

    default List<Maintenance> retrieveAllMaintenances() {
        return retrieveAll();
    }

    default Maintenance addMaintenance(Maintenance entity) {
        return add(entity);
    }

    default Maintenance updateMaintenance(Maintenance entity) {
        return update(entity);
    }

    default Maintenance retrieveMaintenance(Long id) {
        return retrieve(id);
    }

    default void removeMaintenance(Long id) {
        remove(id);
    }
}
