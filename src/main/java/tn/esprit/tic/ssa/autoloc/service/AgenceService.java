package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService implements IAgenceService {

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
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    public void remove(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        repository.deleteById(id);
    }
}
