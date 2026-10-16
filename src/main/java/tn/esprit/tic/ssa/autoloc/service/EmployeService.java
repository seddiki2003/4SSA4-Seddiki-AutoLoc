package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.repository.EmployeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeService implements IEmployeService {

    @Autowired
    private final EmployeRepository repository;

    @Override
    public List<Employe> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Employe add(Employe entity) {
        return repository.save(entity);
    }

    @Override
    public Employe update(Employe entity) {
        return repository.save(entity);
    }

    @Override
    public Employe retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
