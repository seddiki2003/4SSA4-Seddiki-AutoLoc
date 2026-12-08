package tn.esprit.tic.ssa.autoloc.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.dto.EmployeDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;

/**
 * Conversion EmployeDTO -> Employe (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
@RequiredArgsConstructor
public class EmployeMapper {

    private final AgenceRepository agenceRepository;

    public Employe toEntity(EmployeDTO dto) {
        if (dto == null) {
            return null;
        }
        Employe entity = new Employe();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(EmployeDTO dto, Employe entity) {
        if (dto.nom() != null) {
            entity.setNom(dto.nom());
        }
        if (dto.prenom() != null) {
            entity.setPrenom(dto.prenom());
        }
        if (dto.role() != null) {
            entity.setRole(dto.role());
        }
        if (dto.agenceId() != null) {
            Agence lien = agenceRepository.findById(dto.agenceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.agenceId()));
            entity.setAgence(lien);
        }
    }
}
