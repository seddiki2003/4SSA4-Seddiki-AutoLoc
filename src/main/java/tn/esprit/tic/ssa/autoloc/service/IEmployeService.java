package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Employe;
import java.util.List;

public interface IEmployeService {
    List<Employe> retrieveAll();
    Employe add(Employe entity);
    Employe update(Employe entity);
    Employe retrieve(Long id);
    void remove(Long id);
}
