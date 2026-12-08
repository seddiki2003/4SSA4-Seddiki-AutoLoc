package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.dto.EquipementDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.EquipementMapper;
import tn.esprit.tic.ssa.autoloc.service.IEquipementService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EquipementRestController : le controleur n'accepte plus
 * l'entite JPA mais un EquipementDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class EquipementRestControllerTest {

    @Mock
    private IEquipementService equipementService;

    @Mock
    private EquipementMapper equipementMapper;

    @InjectMocks
    private EquipementRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        EquipementDTO dto = new EquipementDTO(null, null);
        Equipement entity = new Equipement();
        when(equipementMapper.toEntity(dto)).thenReturn(entity);
        when(equipementService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(equipementMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        EquipementDTO dto = new EquipementDTO(1L, null);
        Equipement existante = new Equipement();
        when(equipementService.retrieve(1L)).thenReturn(existante);
        when(equipementService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(equipementMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        EquipementDTO dto = new EquipementDTO(null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Equipement e = new Equipement();
        when(equipementService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(equipementService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(equipementService).remove(1L);
    }
}
