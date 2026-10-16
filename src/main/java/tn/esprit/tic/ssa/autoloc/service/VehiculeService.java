package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {

    @Autowired
    private final VehiculeRepository repository;

    @Override
    public List<Vehicule> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Vehicule add(Vehicule entity) {
        return repository.save(entity);
    }

    @Override
    public Vehicule update(Vehicule entity) {
        return repository.save(entity);
    }

    @Override
    public Vehicule retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
