package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import java.util.List;

public interface IEquipementService {
    List<Equipement> retrieveAll();
    Equipement add(Equipement entity);
    Equipement update(Equipement entity);
    Equipement retrieve(Long id);
    void remove(Long id);
}
