package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAll();
    Vehicule add(Vehicule entity);
    Vehicule update(Vehicule entity);
    Vehicule retrieve(Long id);
    void remove(Long id);
}
