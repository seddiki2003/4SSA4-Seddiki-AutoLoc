package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.dto.ContratDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ContratMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class ContratMapperTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private ContratMapper contratMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        Reservation lien1 = new Reservation();
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(lien1));

        ContratDTO dto = new ContratDTO(null, LocalDate.of(2026, 5, 20), new BigDecimal("150.50"), true, 1L);

        Contrat entity = contratMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getDateSignature()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getMontantTotal()).isEqualTo(new BigDecimal("150.50"));
        assertThat(entity.isValide()).isEqualTo(true);
        assertThat(entity.getReservation()).isSameAs(lien1);
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(contratMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Contrat entity = new Contrat();
        ContratDTO vide = new ContratDTO(null, null, null, false, null);

        contratMapper.updateEntity(vide, entity);

        assertThat(entity.getDateSignature()).isNull();
    }

    @Test
    @DisplayName("toEntity : une association introuvable leve ResourceNotFoundException")
    void toEntityAssociationInconnue() {
        when(reservationRepository.findById(99L)).thenReturn(Optional.empty());
        ContratDTO dto = new ContratDTO(null, LocalDate.of(2026, 5, 20), new BigDecimal("150.50"), true, 99L);

        assertThatThrownBy(() -> contratMapper.toEntity(dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
