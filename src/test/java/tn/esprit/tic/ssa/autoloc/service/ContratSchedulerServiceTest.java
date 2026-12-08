package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires du traitement planifie des contrats arrivant a echeance.
 */
@ExtendWith(MockitoExtension.class)
class ContratSchedulerServiceTest {

    @Mock
    private ContratRepository contratRepository;

    @InjectMocks
    private ContratSchedulerService service;

    private void stub(List<Contrat> resultat) {
        when(contratRepository.findContratsArrivantAEcheance(
                ArgumentMatchers.any(LocalDate.class),
                ArgumentMatchers.any(LocalDate.class),
                ArgumentMatchers.eq(StatutReservation.TERMINEE)))
                .thenReturn(resultat);
    }

    @Test
    @DisplayName("aucun contrat a echeance : retourne une liste vide")
    void aucunContrat() {
        stub(List.of());

        assertThat(service.identifierContratsArrivantAEcheance()).isEmpty();
    }

    @Test
    @DisplayName("contrat complet : reservation, client et montant sont traces")
    void contratComplet() {
        Client client = new Client();
        client.setNom("Ben Salah");
        client.setPrenom("Amine");

        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setDateFin(LocalDate.now().plusDays(1));

        Contrat contrat = new Contrat();
        contrat.setIdContrat(1L);
        contrat.setMontantTotal(new BigDecimal("450.00"));
        contrat.setReservation(reservation);

        stub(List.of(contrat));

        assertThat(service.identifierContratsArrivantAEcheance()).containsExactly(contrat);
    }

    @Test
    @DisplayName("contrat sans reservation ni client : le traitement ne casse pas")
    void contratSansReservation() {
        Contrat sansReservation = new Contrat();
        sansReservation.setIdContrat(2L);

        Reservation sansClient = new Reservation();
        Contrat contratSansClient = new Contrat();
        contratSansClient.setIdContrat(3L);
        contratSansClient.setReservation(sansClient);

        stub(List.of(sansReservation, contratSansClient));

        assertThat(service.identifierContratsArrivantAEcheance()).hasSize(2);
    }
}
