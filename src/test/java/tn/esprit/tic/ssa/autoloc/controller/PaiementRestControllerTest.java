package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.dto.PaiementDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.mapper.PaiementMapper;
import tn.esprit.tic.ssa.autoloc.service.IPaiementService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de PaiementRestController : le controleur n'accepte plus
 * l'entite JPA mais un PaiementDTO (rule sonar java:S4684).
 */
@ExtendWith(MockitoExtension.class)
class PaiementRestControllerTest {

    @Mock
    private IPaiementService paiementService;

    @Mock
    private PaiementMapper paiementMapper;

    @InjectMocks
    private PaiementRestController controller;

    @Test
    @DisplayName("add : convertit le dto en entite puis delegue au service")
    void addConvertitLeDto() {
        PaiementDTO dto = new PaiementDTO(null, null, null, null, null);
        Paiement entity = new Paiement();
        when(paiementMapper.toEntity(dto)).thenReturn(entity);
        when(paiementService.add(entity)).thenReturn(entity);

        assertThat(controller.add(dto)).isSameAs(entity);
        verify(paiementMapper).toEntity(dto);
    }

    @Test
    @DisplayName("update : recharge l entite existante avant d appliquer le dto")
    void updateRechargeLEntite() {
        PaiementDTO dto = new PaiementDTO(1L, null, null, null, null);
        Paiement existante = new Paiement();
        when(paiementService.retrieve(1L)).thenReturn(existante);
        when(paiementService.update(existante)).thenReturn(existante);

        assertThat(controller.update(dto)).isSameAs(existante);
        verify(paiementMapper).updateEntity(dto, existante);
    }

    @Test
    @DisplayName("update : un identifiant absent leve InvalidRequestException")
    void updateSansIdentifiant() {
        PaiementDTO dto = new PaiementDTO(null, null, null, null, null);

        assertThatThrownBy(() -> controller.update(dto))
                .isInstanceOf(InvalidRequestException.class);
    }

    @Test
    @DisplayName("retrieveAll et retrieve : delegues au service")
    void lecturesDeleguees() {
        Paiement e = new Paiement();
        when(paiementService.retrieveAll()).thenReturn(java.util.List.of(e));
        when(paiementService.retrieve(1L)).thenReturn(e);

        assertThat(controller.retrieveAll()).containsExactly(e);
        assertThat(controller.retrieve(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("remove : delegue la suppression au service")
    void removeDelegue() {
        controller.remove(1L);

        verify(paiementService).remove(1L);
    }
}
