package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Agence;
import java.util.List;

public interface IAgenceService {
    List<Agence> retrieveAll();
    Agence add(Agence entity);
    Agence update(Agence entity);
    Agence retrieve(Long id);
    void remove(Long id);
}
