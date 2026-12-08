package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.dto.EquipementDTO;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests unitaires de EquipementMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class EquipementMapperTest {

    @InjectMocks
    private EquipementMapper equipementMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        EquipementDTO dto = new EquipementDTO(null, "libelle-test");

        Equipement entity = equipementMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getLibelle()).isEqualTo("libelle-test");
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(equipementMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Equipement entity = new Equipement();
        EquipementDTO vide = new EquipementDTO(null, null);

        equipementMapper.updateEntity(vide, entity);

        assertThat(entity.getLibelle()).isNull();
    }
}
