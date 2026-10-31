package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService implements IEmployeService {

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
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employé", id));
    }

    @Override
    public void remove(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Employé", id);
        }
        repository.deleteById(id);
    }
}
