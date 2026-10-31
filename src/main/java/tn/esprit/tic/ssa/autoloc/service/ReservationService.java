package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements IReservationService {

    private final ReservationRepository repository;

    @Override
    public List<Reservation> retrieveAll() {
        return repository.findAll();
    }

    @Override
    public Reservation add(Reservation entity) {
        return repository.save(entity);
    }

    @Override
    public Reservation update(Reservation entity) {
        return repository.save(entity);
    }

    @Override
    public Reservation retrieve(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Réservation", id));
    }

    @Override
    public void remove(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Réservation", id);
        }
        repository.deleteById(id);
    }
}
