package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationService implements IReservationService {

    @Autowired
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
        return repository.findById(id).orElse(null);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
