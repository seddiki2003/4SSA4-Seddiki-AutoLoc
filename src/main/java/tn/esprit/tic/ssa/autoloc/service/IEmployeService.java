package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Employe;
import java.util.List;

public interface IEmployeService {
    List<Employe> retrieveAll();
    Employe add(Employe entity);
    Employe update(Employe entity);
    Employe retrieve(Long id);
    void remove(Long id);

    default List<Employe> retrieveAllEmployes() {
        return retrieveAll();
    }

    default Employe addEmploye(Employe entity) {
        return add(entity);
    }

    default Employe updateEmploye(Employe entity) {
        return update(entity);
    }

    default Employe retrieveEmploye(Long id) {
        return retrieve(id);
    }

    default void removeEmploye(Long id) {
        remove(id);
    }
}
