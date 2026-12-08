package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutVehicule;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires du traitement planifie de cloture des locations.
 */
@ExtendWith(MockitoExtension.class)
class VehiculeSchedulerServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private VehiculeRepository vehiculeRepository;

    @InjectMocks
    private VehiculeSchedulerService service;

    private void stub(List<Reservation> resultat) {
        when(reservationRepository.findByStatutAndDateFinBefore(
                ArgumentMatchers.eq(StatutReservation.CONFIRMEE),
                ArgumentMatchers.any(LocalDate.class)))
                .thenReturn(resultat);
    }

    @Test
    @DisplayName("aucune location echue : retourne 0 et n enregistre rien")
    void aucuneLocation() {
        stub(List.of());

        assertThat(service.cloturerLocationsTerminees()).isZero();
        verify(reservationRepository, never()).saveAll(ArgumentMatchers.anyList());
    }

    @Test
    @DisplayName("location echue : reservation TERMINEE et vehicule remis a DISPONIBLE")
    void locationEchueLibereLeVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("200 TU 1234");
        vehicule.setStatut(StatutVehicule.LOUE);

        Reservation reservation = new Reservation();
        reservation.setIdReservation(1L);
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setVehicule(vehicule);

        stub(List.of(reservation));

        assertThat(service.cloturerLocationsTerminees()).isEqualTo(1);
        assertThat(reservation.getStatut()).isEqualTo(StatutReservation.TERMINEE);
        assertThat(vehicule.getStatut()).isEqualTo(StatutVehicule.DISPONIBLE);
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    @DisplayName("vehicule en MAINTENANCE : il reste indisponible")
    void vehiculeEnMaintenanceResteIndisponible() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("201 TU 5678");
        vehicule.setStatut(StatutVehicule.MAINTENANCE);

        Reservation reservation = new Reservation();
        reservation.setIdReservation(2L);
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setVehicule(vehicule);

        stub(List.of(reservation));

        assertThat(service.cloturerLocationsTerminees()).isEqualTo(1);
        assertThat(reservation.getStatut()).isEqualTo(StatutReservation.TERMINEE);
        assertThat(vehicule.getStatut()).isEqualTo(StatutVehicule.MAINTENANCE);
        verify(vehiculeRepository, never()).save(ArgumentMatchers.any(Vehicule.class));
    }

    @Test
    @DisplayName("reservation sans vehicule : cloturee sans erreur")
    void reservationSansVehicule() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(3L);
        reservation.setStatut(StatutReservation.CONFIRMEE);

        stub(List.of(reservation));

        assertThat(service.cloturerLocationsTerminees()).isEqualTo(1);
        assertThat(reservation.getStatut()).isEqualTo(StatutReservation.TERMINEE);
        verify(vehiculeRepository, never()).save(ArgumentMatchers.any(Vehicule.class));
    }
}
