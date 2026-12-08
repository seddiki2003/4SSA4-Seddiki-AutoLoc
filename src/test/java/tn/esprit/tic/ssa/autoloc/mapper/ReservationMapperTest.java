package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.Optional;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.ReservationDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ClientRepository;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ReservationMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class ReservationMapperTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ReservationMapper reservationMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        Vehicule lien1 = new Vehicule();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(lien1));
        Client lien2 = new Client();
        when(clientRepository.findById(2L)).thenReturn(Optional.of(lien2));

        ReservationDTO dto = new ReservationDTO(null, LocalDate.of(2026, 5, 20), LocalDate.of(2026, 5, 20), StatutReservation.values()[0], 1L, 2L);

        Reservation entity = reservationMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getDateDebut()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getDateFin()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getStatut()).isEqualTo(StatutReservation.values()[0]);
        assertThat(entity.getVehicule()).isSameAs(lien1);
        assertThat(entity.getClient()).isSameAs(lien2);
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(reservationMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Reservation entity = new Reservation();
        ReservationDTO vide = new ReservationDTO(null, null, null, null, null, null);

        reservationMapper.updateEntity(vide, entity);

        assertThat(entity.getDateDebut()).isNull();
    }

    @Test
    @DisplayName("toEntity : une association introuvable leve ResourceNotFoundException")
    void toEntityAssociationInconnue() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());
        ReservationDTO dto = new ReservationDTO(null, LocalDate.of(2026, 5, 20), LocalDate.of(2026, 5, 20), StatutReservation.values()[0], 99L, 2L);

        assertThatThrownBy(() -> reservationMapper.toEntity(dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
