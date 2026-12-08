package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de AgenceService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class AgenceServiceTest {

    @Mock
    private AgenceRepository agenceRepository;

    @InjectMocks
    private AgenceService agenceService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Agence e = new Agence();
        when(agenceRepository.findAll()).thenReturn(List.of(e));

        assertThat(agenceService.retrieveAll()).containsExactly(e);
        assertThat(agenceService.retrieveAllAgences()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Agence e = new Agence();
        when(agenceRepository.save(e)).thenReturn(e);

        assertThat(agenceService.add(e)).isSameAs(e);
        assertThat(agenceService.addAgence(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Agence e = new Agence();
        when(agenceRepository.save(e)).thenReturn(e);

        assertThat(agenceService.update(e)).isSameAs(e);
        assertThat(agenceService.updateAgence(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Agence e = new Agence();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(agenceService.retrieve(1L)).isSameAs(e);
        assertThat(agenceService.retrieveAgence(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> agenceService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        agenceService.remove(1L);
        agenceService.removeAgence(1L);

        verify(agenceRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(agenceRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> agenceService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(agenceRepository, never()).deleteById(99L);
    }
}
