package tn.esprit.tic.ssa.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Méthode dérivée : réservations d'un statut donné dont la date de fin est déjà passée,
     * c'est-à-dire les locations terminées mais pas encore clôturées.
     */
    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);
}
