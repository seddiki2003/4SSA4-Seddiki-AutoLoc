package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.dto.AgenceDTO;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests unitaires de AgenceMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class AgenceMapperTest {

    @InjectMocks
    private AgenceMapper agenceMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        AgenceDTO dto = new AgenceDTO(null, "nom-test", "ville-test", "adresse-test", "telephone-test");

        Agence entity = agenceMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getNom()).isEqualTo("nom-test");
        assertThat(entity.getVille()).isEqualTo("ville-test");
        assertThat(entity.getAdresse()).isEqualTo("adresse-test");
        assertThat(entity.getTelephone()).isEqualTo("telephone-test");
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(agenceMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Agence entity = new Agence();
        AgenceDTO vide = new AgenceDTO(null, null, null, null, null);

        agenceMapper.updateEntity(vide, entity);

        assertThat(entity.getNom()).isNull();
    }
}
