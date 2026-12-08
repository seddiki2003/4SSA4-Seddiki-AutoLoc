package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.dto.MaintenanceDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.MaintenanceMapper;
import tn.esprit.tic.ssa.autoloc.service.IMaintenanceService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de MaintenanceRestController : le controleur n'accepte plus
 * l'entite JPA mais un MaintenanceDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class MaintenanceRestControllerTest {

    @Mock
    private IMaintenanceService maintenanceService;

    @Mock
    private MaintenanceMapper maintenanceMapper;

    @InjectMocks
    private MaintenanceRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        MaintenanceDTO dto = new MaintenanceDTO(null, null, null, null, null);
        Maintenance entity = new Maintenance();
        when(maintenanceMapper.toEntity(dto)).thenReturn(entity);
        when(maintenanceService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(maintenanceMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        MaintenanceDTO dto = new MaintenanceDTO(1L, null, null, null, null);
        Maintenance existante = new Maintenance();
        when(maintenanceService.retrieve(1L)).thenReturn(existante);
        when(maintenanceService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(maintenanceMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        MaintenanceDTO dto = new MaintenanceDTO(null, null, null, null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Maintenance e = new Maintenance();
        when(maintenanceService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(maintenanceService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(maintenanceService).remove(1L);
    }
}
