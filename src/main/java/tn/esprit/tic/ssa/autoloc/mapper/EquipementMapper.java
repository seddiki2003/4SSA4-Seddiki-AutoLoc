package tn.esprit.tic.ssa.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.dto.EquipementDTO;

/**
 * Conversion EquipementDTO -> Equipement (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
public class EquipementMapper {

    public Equipement toEntity(EquipementDTO dto) {
        if (dto == null) {
            return null;
        }
        Equipement entity = new Equipement();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(EquipementDTO dto, Equipement entity) {
        if (dto.libelle() != null) {
            entity.setLibelle(dto.libelle());
        }

    }
}
