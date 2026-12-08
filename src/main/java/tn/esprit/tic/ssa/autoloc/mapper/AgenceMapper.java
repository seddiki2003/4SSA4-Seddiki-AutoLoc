package tn.esprit.tic.ssa.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.dto.AgenceDTO;

/**
 * Conversion AgenceDTO -> Agence (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
public class AgenceMapper {

    public Agence toEntity(AgenceDTO dto) {
        if (dto == null) {
            return null;
        }
        Agence entity = new Agence();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(AgenceDTO dto, Agence entity) {
        if (dto.nom() != null) {
            entity.setNom(dto.nom());
        }
        if (dto.ville() != null) {
            entity.setVille(dto.ville());
        }
        if (dto.adresse() != null) {
            entity.setAdresse(dto.adresse());
        }
        if (dto.telephone() != null) {
            entity.setTelephone(dto.telephone());
        }

    }
}
