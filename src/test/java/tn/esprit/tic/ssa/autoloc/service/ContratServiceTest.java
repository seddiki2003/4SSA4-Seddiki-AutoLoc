package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ContratService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class ContratServiceTest {

    @Mock
    private ContratRepository contratRepository;

    @InjectMocks
    private ContratService contratService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Contrat e = new Contrat();
        when(contratRepository.findAll()).thenReturn(List.of(e));

        assertThat(contratService.retrieveAll()).containsExactly(e);
        assertThat(contratService.retrieveAllContrats()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Contrat e = new Contrat();
        when(contratRepository.save(e)).thenReturn(e);

        assertThat(contratService.add(e)).isSameAs(e);
        assertThat(contratService.addContrat(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Contrat e = new Contrat();
        when(contratRepository.save(e)).thenReturn(e);

        assertThat(contratService.update(e)).isSameAs(e);
        assertThat(contratService.updateContrat(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Contrat e = new Contrat();
        when(contratRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(contratService.retrieve(1L)).isSameAs(e);
        assertThat(contratService.retrieveContrat(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(contratRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> contratService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(contratRepository.existsById(1L)).thenReturn(true);

        contratService.remove(1L);
        contratService.removeContrat(1L);

        verify(contratRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(contratRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> contratService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(contratRepository, never()).deleteById(99L);
    }
}
