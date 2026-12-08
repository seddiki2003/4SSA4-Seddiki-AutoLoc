package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.domain.RoleEmploye;
import tn.esprit.tic.ssa.autoloc.dto.EmployeDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de EmployeMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class EmployeMapperTest {

    @Mock
    private AgenceRepository agenceRepository;

    @InjectMocks
    private EmployeMapper employeMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        Agence lien1 = new Agence();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(lien1));

        EmployeDTO dto = new EmployeDTO(null, "nom-test", "prenom-test", RoleEmploye.values()[0], 1L);

        Employe entity = employeMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getNom()).isEqualTo("nom-test");
        assertThat(entity.getPrenom()).isEqualTo("prenom-test");
        assertThat(entity.getRole()).isEqualTo(RoleEmploye.values()[0]);
        assertThat(entity.getAgence()).isSameAs(lien1);
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(employeMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Employe entity = new Employe();
        EmployeDTO vide = new EmployeDTO(null, null, null, null, null);

        employeMapper.updateEntity(vide, entity);

        assertThat(entity.getNom()).isNull();
    }

    @Test
    @DisplayName("toEntity : une association introuvable leve ResourceNotFoundException")
    void toEntityAssociationInconnue() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());
        EmployeDTO dto = new EmployeDTO(null, "nom-test", "prenom-test", RoleEmploye.values()[0], 99L);

        assertThatThrownBy(() -> employeMapper.toEntity(dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
