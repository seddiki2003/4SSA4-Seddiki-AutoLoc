package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {

    @Autowired
    private final AgenceRepository repository;

    @Override
    public List<Agence> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Agence add(Agence entity) {
        return repository.save(entity);
    }

    @Override
    public Agence update(Agence entity) {
        return repository.save(entity);
    }

    @Override
    public Agence retrieve(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
