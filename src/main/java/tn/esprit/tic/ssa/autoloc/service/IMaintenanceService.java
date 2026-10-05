package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import java.util.List;

public interface IMaintenanceService {
    List<Maintenance> retrieveAll();
    Maintenance add(Maintenance entity);
    Maintenance update(Maintenance entity);
    Maintenance retrieve(Long id);
    void remove(Long id);
}
