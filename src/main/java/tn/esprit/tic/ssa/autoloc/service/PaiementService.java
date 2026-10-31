package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementService implements IPaiementService {

    private final PaiementRepository repository;

    @Override
    public List<Paiement> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Paiement add(Paiement entity) {
        return repository.save(entity);
    }

    @Override
    public Paiement update(Paiement entity) {
        return repository.save(entity);
    }

    @Override
    public Paiement retrieve(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
    }

    @Override
    public void remove(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Paiement", id);
        }
        repository.deleteById(id);
    }
}
