package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.repository.PaiementRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class PaiementService implements IPaiementService {

    @Autowired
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
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
