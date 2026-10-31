package tn.esprit.tic.ssa.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.VehiculeDTO;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;

/**
 * Conversion Vehicule (entité JPA) <-> VehiculeDTO.
 * Les associations (ids des entités liées) sont résolues dans la couche service.
 */
@Component
public class VehiculeMapper {

    public VehiculeDTO toDto(Vehicule entity) {
        if (entity == null) {
            return null;
        }
        Agence agence = entity.getAgence();
        return new VehiculeDTO(
                entity.getIdVehicule(),
                entity.getImmatriculation(),
                entity.getMarque(),
                entity.getModele(),
                entity.getCategorie(),
                entity.getTarifJournalier(),
                entity.getStatut(),
                agence != null ? agence.getIdAgence() : null,
                entity.getEquipements().stream().map(Equipement::getIdEquipement).toList(),
                agence != null ? agence.getNom() : null
        );
    }

    public Vehicule toEntity(VehiculeDTO dto) {
        if (dto == null) {
            return null;
        }
        Vehicule entity = new Vehicule();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs simples du DTO dans une entité existante (utilisé pour la mise à jour).
     */
    public void updateEntity(VehiculeDTO dto, Vehicule entity) {
        entity.setImmatriculation(dto.immatriculation());
        entity.setMarque(dto.marque());
        entity.setModele(dto.modele());
        entity.setCategorie(dto.categorie());
        entity.setTarifJournalier(dto.tarifJournalier());
        if (dto.statut() != null) {
            entity.setStatut(dto.statut());
        }
    }
}
