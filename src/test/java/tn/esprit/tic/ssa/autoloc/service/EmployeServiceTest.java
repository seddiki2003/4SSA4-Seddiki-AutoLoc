package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.EmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EmployeService (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class EmployeServiceTest {

    @Mock
    private EmployeRepository employeRepository;

    @InjectMocks
    private EmployeService employeService;

    @Test
    @DisplayName("retrieveAll : delegue findAll au repository")
    void retrieveAllDelegue() {
        Employe e = new Employe();
        when(employeRepository.findAll()).thenReturn(List.of(e));

        assertThat(employeService.retrieveAll()).containsExactly(e);
        assertThat(employeService.retrieveAllEmployes()).containsExactly(e);
    }

    @Test
    @DisplayName("add : enregistre l entite")
    void addEnregistre() {
        Employe e = new Employe();
        when(employeRepository.save(e)).thenReturn(e);

        assertThat(employeService.add(e)).isSameAs(e);
        assertThat(employeService.addEmploye(e)).isSameAs(e);
    }

    @Test
    @DisplayName("update : enregistre l entite modifiee")
    void updateEnregistre() {
        Employe e = new Employe();
        when(employeRepository.save(e)).thenReturn(e);

        assertThat(employeService.update(e)).isSameAs(e);
        assertThat(employeService.updateEmploye(e)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : retourne l entite trouvee")
    void retrieveTrouve() {
        Employe e = new Employe();
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertThat(employeService.retrieve(1L)).isSameAs(e);
        assertThat(employeService.retrieveEmploye(1L)).isSameAs(e);
    }

    @Test
    @DisplayName("retrieve : un id inconnu leve ResourceNotFoundException")
    void retrieveInconnu() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> employeService.retrieve(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("remove : supprime une entite existante")
    void removeExistante() {
        when(employeRepository.existsById(1L)).thenReturn(true);

        employeService.remove(1L);
        employeService.removeEmploye(1L);

        verify(employeRepository, org.mockito.Mockito.times(2)).deleteById(1L);
    }

    @Test
    @DisplayName("remove : un id inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnu() {
        when(employeRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> employeService.remove(99L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(employeRepository, never()).deleteById(99L);
    }
}
