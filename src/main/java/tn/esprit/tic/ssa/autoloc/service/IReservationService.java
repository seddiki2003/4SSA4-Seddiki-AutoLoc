package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAll();
    Reservation add(Reservation entity);
    Reservation update(Reservation entity);
    Reservation retrieve(Long id);
    void remove(Long id);
}
