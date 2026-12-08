package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.Optional;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.MaintenanceDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de MaintenanceMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class MaintenanceMapperTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @InjectMocks
    private MaintenanceMapper maintenanceMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        Vehicule lien1 = new Vehicule();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(lien1));

        MaintenanceDTO dto = new MaintenanceDTO(null, LocalDate.of(2026, 5, 20), LocalDate.of(2026, 5, 20), "description-test", 1L);

        Maintenance entity = maintenanceMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getDateDebut()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getDateFin()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getDescription()).isEqualTo("description-test");
        assertThat(entity.getVehicule()).isSameAs(lien1);
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(maintenanceMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Maintenance entity = new Maintenance();
        MaintenanceDTO vide = new MaintenanceDTO(null, null, null, null, null);

        maintenanceMapper.updateEntity(vide, entity);

        assertThat(entity.getDateDebut()).isNull();
    }

    @Test
    @DisplayName("toEntity : une association introuvable leve ResourceNotFoundException")
    void toEntityAssociationInconnue() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());
        MaintenanceDTO dto = new MaintenanceDTO(null, LocalDate.of(2026, 5, 20), LocalDate.of(2026, 5, 20), "description-test", 99L);

        assertThatThrownBy(() -> maintenanceMapper.toEntity(dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
