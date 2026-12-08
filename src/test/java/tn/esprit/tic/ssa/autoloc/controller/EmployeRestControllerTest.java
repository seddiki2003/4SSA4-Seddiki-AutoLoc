package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.dto.EmployeDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.EmployeMapper;
import tn.esprit.tic.ssa.autoloc.service.IEmployeService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EmployeRestController : le controleur n'accepte plus
 * l'entite JPA mais un EmployeDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class EmployeRestControllerTest {

    @Mock
    private IEmployeService employeService;

    @Mock
    private EmployeMapper employeMapper;

    @InjectMocks
    private EmployeRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        EmployeDTO dto = new EmployeDTO(null, null, null, null, null);
        Employe entity = new Employe();
        when(employeMapper.toEntity(dto)).thenReturn(entity);
        when(employeService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(employeMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        EmployeDTO dto = new EmployeDTO(1L, null, null, null, null);
        Employe existante = new Employe();
        when(employeService.retrieve(1L)).thenReturn(existante);
        when(employeService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(employeMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        EmployeDTO dto = new EmployeDTO(null, null, null, null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Employe e = new Employe();
        when(employeService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(employeService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(employeService).remove(1L);
    }
}
