package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.repository.EquipementRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipementService implements IEquipementService {

    @Autowired
    private final EquipementRepository repository;

    @Override
    public List<Equipement> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Equipement add(Equipement entity) {
        return repository.save(entity);
    }

    @Override
    public Equipement update(Equipement entity) {
        return repository.save(entity);
    }

    @Override
    public Equipement retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
