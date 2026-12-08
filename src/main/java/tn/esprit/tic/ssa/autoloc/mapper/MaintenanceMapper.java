package tn.esprit.tic.ssa.autoloc.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.MaintenanceDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

/**
 * Conversion MaintenanceDTO -> Maintenance (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
@RequiredArgsConstructor
public class MaintenanceMapper {

    private final VehiculeRepository vehiculeRepository;

    public Maintenance toEntity(MaintenanceDTO dto) {
        if (dto == null) {
            return null;
        }
        Maintenance entity = new Maintenance();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(MaintenanceDTO dto, Maintenance entity) {
        if (dto.dateDebut() != null) {
            entity.setDateDebut(dto.dateDebut());
        }
        if (dto.dateFin() != null) {
            entity.setDateFin(dto.dateFin());
        }
        if (dto.description() != null) {
            entity.setDescription(dto.description());
        }
        if (dto.vehiculeId() != null) {
            Vehicule lien = vehiculeRepository.findById(dto.vehiculeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.vehiculeId()));
            entity.setVehicule(lien);
        }
    }
}
