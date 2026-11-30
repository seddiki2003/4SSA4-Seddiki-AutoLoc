package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutVehicule;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Traitement planifié de clôture des locations arrivées à leur terme.
 *
 * <p>Exécution chaque jour à 1h00 : pour toute réservation confirmée dont la date
 * de fin est dépassée, le statut de la réservation passe à
 * {@link StatutReservation#TERMINEE} et le véhicule associé redevient
 * {@link StatutVehicule#DISPONIBLE}.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    /** Tous les jours, à 1h00 (sec min heure jour mois jourSemaine). */
    private static final String CRON_QUOTIDIEN_1H = "0 0 1 * * *";

    private static final String FUSEAU = "Africa/Tunis";

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;

    /**
     * Clôture les locations terminées et remet les véhicules à disposition.
     *
     * @return le nombre de locations clôturées
     */
    @Scheduled(cron = CRON_QUOTIDIEN_1H, zone = FUSEAU)
    @Transactional
    public int cloturerLocationsTerminees() {
        LocalDate aujourdHui = LocalDate.now();
        List<Reservation> locationsEchues =
                reservationRepository.findByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, aujourdHui);

        if (locationsEchues.isEmpty()) {
            log.info("[Scheduler véhicules] Aucune location à clôturer à la date du {}", aujourdHui);
            return 0;
        }

        locationsEchues.forEach(this::cloturerLocation);
        reservationRepository.saveAll(locationsEchues);

        log.info("[Scheduler véhicules] {} location(s) clôturée(s) à la date du {}",
                locationsEchues.size(), aujourdHui);
        return locationsEchues.size();
    }

    /** Passe la réservation à TERMINEE et libère le véhicule associé. */
    private void cloturerLocation(Reservation reservation) {
        reservation.setStatut(StatutReservation.TERMINEE);
        Vehicule vehicule = reservation.getVehicule();

        if (vehicule == null) {
            log.warn("   -> réservation n°{} clôturée sans véhicule associé", reservation.getIdReservation());
            return;
        }

        // Un véhicule immobilisé en atelier ne redevient pas disponible automatiquement.
        if (vehicule.getStatut() == StatutVehicule.MAINTENANCE) {
            log.info("   -> réservation n°{} TERMINEE | véhicule {} laissé en MAINTENANCE",
                    reservation.getIdReservation(), vehicule.getImmatriculation());
            return;
        }

        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehiculeRepository.save(vehicule);
        log.info("   -> réservation n°{} TERMINEE | véhicule {} remis à DISPONIBLE",
                reservation.getIdReservation(), vehicule.getImmatriculation());
    }
}
