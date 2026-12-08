package tn.esprit.tic.ssa.autoloc.mapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.ModePaiement;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.dto.PaiementDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de PaiementMapper (Atelier 5 - couverture JaCoCo).
 */
@ExtendWith(MockitoExtension.class)
class PaiementMapperTest {

    @Mock
    private ContratRepository contratRepository;

    @InjectMocks
    private PaiementMapper paiementMapper;

    @Test
    @DisplayName("toEntity : copie les champs autorises et resout les associations")
    void toEntityCopieLesChamps() {
        Contrat lien1 = new Contrat();
        when(contratRepository.findById(1L)).thenReturn(Optional.of(lien1));

        PaiementDTO dto = new PaiementDTO(null, new BigDecimal("150.50"), LocalDate.of(2026, 5, 20), ModePaiement.values()[0], 1L);

        Paiement entity = paiementMapper.toEntity(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getMontant()).isEqualTo(new BigDecimal("150.50"));
        assertThat(entity.getDatePaiement()).isEqualTo(LocalDate.of(2026, 5, 20));
        assertThat(entity.getModePaiement()).isEqualTo(ModePaiement.values()[0]);
        assertThat(entity.getContrat()).isSameAs(lien1);
    }

    @Test
    @DisplayName("toEntity : un dto null retourne null")
    void toEntityNullRetourneNull() {
        assertThat(paiementMapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("updateEntity : les champs null du dto ne remplacent pas l existant")
    void updateEntityIgnoreLesChampsNull() {
        Paiement entity = new Paiement();
        PaiementDTO vide = new PaiementDTO(null, null, null, null, null);

        paiementMapper.updateEntity(vide, entity);

        assertThat(entity.getMontant()).isNull();
    }

    @Test
    @DisplayName("toEntity : une association introuvable leve ResourceNotFoundException")
    void toEntityAssociationInconnue() {
        when(contratRepository.findById(99L)).thenReturn(Optional.empty());
        PaiementDTO dto = new PaiementDTO(null, new BigDecimal("150.50"), LocalDate.of(2026, 5, 20), ModePaiement.values()[0], 99L);

        assertThatThrownBy(() -> paiementMapper.toEntity(dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
