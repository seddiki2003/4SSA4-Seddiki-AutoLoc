package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.repository.MaintenanceRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class MaintenanceService implements IMaintenanceService {

    @Autowired
    private final MaintenanceRepository repository;

    @Override
    public List<Maintenance> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Maintenance add(Maintenance entity) {
        return repository.save(entity);
    }

    @Override
    public Maintenance update(Maintenance entity) {
        return repository.save(entity);
    }

    @Override
    public Maintenance retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
