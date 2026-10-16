package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAll();
    Reservation add(Reservation entity);
    Reservation update(Reservation entity);
    Reservation retrieve(Long id);
    void remove(Long id);

    default List<Reservation> retrieveAllReservations() {
        return retrieveAll();
    }

    default Reservation addReservation(Reservation entity) {
        return add(entity);
    }

    default Reservation updateReservation(Reservation entity) {
        return update(entity);
    }

    default Reservation retrieveReservation(Long id) {
        return retrieve(id);
    }

    default void removeReservation(Long id) {
        remove(id);
    }
}
