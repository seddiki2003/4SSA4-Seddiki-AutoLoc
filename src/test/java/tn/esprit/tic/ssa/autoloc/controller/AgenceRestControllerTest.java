package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.dto.AgenceDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.AgenceMapper;
import tn.esprit.tic.ssa.autoloc.service.IAgenceService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de AgenceRestController : le controleur n'accepte plus
 * l'entite JPA mais un AgenceDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class AgenceRestControllerTest {

    @Mock
    private IAgenceService agenceService;

    @Mock
    private AgenceMapper agenceMapper;

    @InjectMocks
    private AgenceRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        AgenceDTO dto = new AgenceDTO(null, null, null, null, null);
        Agence entity = new Agence();
        when(agenceMapper.toEntity(dto)).thenReturn(entity);
        when(agenceService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(agenceMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        AgenceDTO dto = new AgenceDTO(1L, null, null, null, null);
        Agence existante = new Agence();
        when(agenceService.retrieve(1L)).thenReturn(existante);
        when(agenceService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(agenceMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        AgenceDTO dto = new AgenceDTO(null, null, null, null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Agence e = new Agence();
        when(agenceService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(agenceService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(agenceService).remove(1L);
    }
}
