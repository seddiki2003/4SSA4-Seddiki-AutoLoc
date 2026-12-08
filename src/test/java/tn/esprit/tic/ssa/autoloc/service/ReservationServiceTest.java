package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ReservationService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private ReservationService reservationService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Reservation e = new Reservation();
        when(reservationRepository.findAll()).thenReturn(List.of(e));

        assertThat(reservationService.retrieveAll()).containsExactly(e);
        assertThat(reservationService.retrieveAllReservations()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Reservation e = new Reservation();
        when(reservationRepository.save(e)).thenReturn(e);

        assertThat(reservationService.add(e)).isSameAs(e);
        assertThat(reservationService.addReservation(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Reservation e = new Reservation();
        when(reservationRepository.save(e)).thenReturn(e);

        assertThat(reservationService.update(e)).isSameAs(e);
        assertThat(reservationService.updateReservation(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Reservation e = new Reservation();
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(reservationService.retrieve(1L)).isSameAs(e);
        assertThat(reservationService.retrieveReservation(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(reservationRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> reservationService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(reservationRepository.existsById(1L)).thenReturn(true);

        reservationService.remove(1L);
        reservationService.removeReservation(1L);

        verify(reservationRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(reservationRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> reservationService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(reservationRepository, never()).deleteById(99L);
    }
}
