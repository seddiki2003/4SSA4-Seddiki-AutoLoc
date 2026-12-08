package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.dto.ReservationDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.ReservationMapper;
import tn.esprit.tic.ssa.autoloc.service.IReservationService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ReservationRestController : le controleur n'accepte plus
 * l'entite JPA mais un ReservationDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class ReservationRestControllerTest {

    @Mock
    private IReservationService reservationService;

    @Mock
    private ReservationMapper reservationMapper;

    @InjectMocks
    private ReservationRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        ReservationDTO dto = new ReservationDTO(null, null, null, null, null, null);
        Reservation entity = new Reservation();
        when(reservationMapper.toEntity(dto)).thenReturn(entity);
        when(reservationService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(reservationMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        ReservationDTO dto = new ReservationDTO(1L, null, null, null, null, null);
        Reservation existante = new Reservation();
        when(reservationService.retrieve(1L)).thenReturn(existante);
        when(reservationService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(reservationMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        ReservationDTO dto = new ReservationDTO(null, null, null, null, null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Reservation e = new Reservation();
        when(reservationService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(reservationService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(reservationService).remove(1L);
    }
}
