package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.PaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de PaiementService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class PaiementServiceTest {

    @Mock
    private PaiementRepository paiementRepository;

    @InjectMocks
    private PaiementService paiementService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Paiement e = new Paiement();
        when(paiementRepository.findAll()).thenReturn(List.of(e));

        assertThat(paiementService.retrieveAll()).containsExactly(e);
        assertThat(paiementService.retrieveAllPaiements()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Paiement e = new Paiement();
        when(paiementRepository.save(e)).thenReturn(e);

        assertThat(paiementService.add(e)).isSameAs(e);
        assertThat(paiementService.addPaiement(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Paiement e = new Paiement();
        when(paiementRepository.save(e)).thenReturn(e);

        assertThat(paiementService.update(e)).isSameAs(e);
        assertThat(paiementService.updatePaiement(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Paiement e = new Paiement();
        when(paiementRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(paiementService.retrieve(1L)).isSameAs(e);
        assertThat(paiementService.retrievePaiement(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(paiementRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> paiementService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(paiementRepository.existsById(1L)).thenReturn(true);

        paiementService.remove(1L);
        paiementService.removePaiement(1L);

        verify(paiementRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(paiementRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> paiementService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(paiementRepository, never()).deleteById(99L);
    }
}
