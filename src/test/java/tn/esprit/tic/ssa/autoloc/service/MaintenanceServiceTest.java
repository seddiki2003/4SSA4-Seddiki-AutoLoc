package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.MaintenanceRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de MaintenanceService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class MaintenanceServiceTest {

    @Mock
    private MaintenanceRepository maintenanceRepository;

    @InjectMocks
    private MaintenanceService maintenanceService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Maintenance e = new Maintenance();
        when(maintenanceRepository.findAll()).thenReturn(List.of(e));

        assertThat(maintenanceService.retrieveAll()).containsExactly(e);
        assertThat(maintenanceService.retrieveAllMaintenances()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Maintenance e = new Maintenance();
        when(maintenanceRepository.save(e)).thenReturn(e);

        assertThat(maintenanceService.add(e)).isSameAs(e);
        assertThat(maintenanceService.addMaintenance(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Maintenance e = new Maintenance();
        when(maintenanceRepository.save(e)).thenReturn(e);

        assertThat(maintenanceService.update(e)).isSameAs(e);
        assertThat(maintenanceService.updateMaintenance(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Maintenance e = new Maintenance();
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(maintenanceService.retrieve(1L)).isSameAs(e);
        assertThat(maintenanceService.retrieveMaintenance(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(maintenanceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> maintenanceService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(maintenanceRepository.existsById(1L)).thenReturn(true);

        maintenanceService.remove(1L);
        maintenanceService.removeMaintenance(1L);

        verify(maintenanceRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(maintenanceRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> maintenanceService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(maintenanceRepository, never()).deleteById(99L);
    }
}
