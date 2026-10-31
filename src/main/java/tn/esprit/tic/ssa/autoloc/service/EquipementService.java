package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.EquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementService implements IEquipementService {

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
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Équipement", id));
    }

    @Override
    public void remove(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Équipement", id);
        }
        repository.deleteById(id);
    }
}
