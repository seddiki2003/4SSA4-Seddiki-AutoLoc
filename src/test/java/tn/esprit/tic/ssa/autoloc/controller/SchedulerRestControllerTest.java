package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.service.ContratSchedulerService;
import tn.esprit.tic.ssa.autoloc.service.VehiculeSchedulerService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires du declenchement manuel des traitements planifies.
 */
@ExtendWith(MockitoExtension.class)
class SchedulerRestControllerTest {

    @Mock
    private ContratSchedulerService contratSchedulerService;

    @Mock
    private VehiculeSchedulerService vehiculeSchedulerService;

    @InjectMocks
    private SchedulerRestController controller;

    @Test
    @DisplayName("contrats a echeance : un contrat complet est converti en DTO")
    void contratCompletConvertiEnDto() {
        Client client = new Client();
        client.setNom("Ben Salah");
        client.setPrenom("Amine");

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("200 TU 1234");

        Reservation reservation = new Reservation();
        reservation.setIdReservation(7L);
        reservation.setDateFin(LocalDate.of(2026, 5, 20));
        reservation.setClient(client);
        reservation.setVehicule(vehicule);

        Contrat contrat = new Contrat();
        contrat.setIdContrat(3L);
        contrat.setMontantTotal(new BigDecimal("450.00"));
        contrat.setReservation(reservation);

        when(contratSchedulerService.identifierContratsArrivantAEcheance()).thenReturn(List.of(contrat));

        var resultat = controller.contratsArrivantAEcheance();

        assertThat(resultat).hasSize(1);
        assertThat(resultat.get(0).idContrat()).isEqualTo(3L);
        assertThat(resultat.get(0).idReservation()).isEqualTo(7L);
        assertThat(resultat.get(0).client()).isEqualTo("Ben Salah Amine");
    }

    @Test
    @DisplayName("contrats a echeance : un contrat sans reservation retombe sur les valeurs par defaut")
    void contratSansReservation() {
        Contrat contrat = new Contrat();
        contrat.setIdContrat(4L);

        when(contratSchedulerService.identifierContratsArrivantAEcheance()).thenReturn(List.of(contrat));

        var resultat = controller.contratsArrivantAEcheance();

        assertThat(resultat).hasSize(1);
        assertThat(resultat.get(0).idReservation()).isNull();
        assertThat(resultat.get(0).client()).isEqualTo("non renseigné");
    }

    @Test
    @DisplayName("cloturer les locations : aucune location a traiter")
    void cloturerAucuneLocation() {
        when(vehiculeSchedulerService.cloturerLocationsTerminees()).thenReturn(0);

        var resultat = controller.cloturerLocationsTerminees();

        assertThat(resultat).containsEntry("locationsCloturees", 0);
        assertThat(resultat.get("message")).isEqualTo("Aucune location à clôturer");
    }

    @Test
    @DisplayName("cloturer les locations : deux locations clôturees")
    void cloturerDeuxLocations() {
        when(vehiculeSchedulerService.cloturerLocationsTerminees()).thenReturn(2);

        var resultat = controller.cloturerLocationsTerminees();

        assertThat(resultat).containsEntry("locationsCloturees", 2);
        assertThat(resultat.get("message").toString()).contains("2 location(s)");
    }
}
