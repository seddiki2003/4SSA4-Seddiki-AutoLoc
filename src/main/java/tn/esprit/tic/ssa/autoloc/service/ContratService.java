package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ContratService implements IContratService {

    @Autowired
    private final ContratRepository repository;

    @Override
    public List<Contrat> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Contrat add(Contrat entity) {
        return repository.save(entity);
    }

    @Override
    public Contrat update(Contrat entity) {
        return repository.save(entity);
    }

    @Override
    public Contrat retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
