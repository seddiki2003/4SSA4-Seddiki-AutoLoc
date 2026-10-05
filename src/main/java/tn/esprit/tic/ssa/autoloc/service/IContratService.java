package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import java.util.List;

public interface IContratService {
    List<Contrat> retrieveAll();
    Contrat add(Contrat entity);
    Contrat update(Contrat entity);
    Contrat retrieve(Long id);
    void remove(Long id);
}
