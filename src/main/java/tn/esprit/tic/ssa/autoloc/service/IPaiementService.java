package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import java.util.List;

public interface IPaiementService {
    List<Paiement> retrieveAll();
    Paiement add(Paiement entity);
    Paiement update(Paiement entity);
    Paiement retrieve(Long id);
    void remove(Long id);
}
