package tn.esprit.tic.ssa.autoloc.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.ReservationDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ClientRepository;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

/**
 * Conversion ReservationDTO -> Reservation (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
@RequiredArgsConstructor
public class ReservationMapper {

    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;

    public Reservation toEntity(ReservationDTO dto) {
        if (dto == null) {
            return null;
        }
        Reservation entity = new Reservation();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(ReservationDTO dto, Reservation entity) {
        if (dto.dateDebut() != null) {
            entity.setDateDebut(dto.dateDebut());
        }
        if (dto.dateFin() != null) {
            entity.setDateFin(dto.dateFin());
        }
        if (dto.statut() != null) {
            entity.setStatut(dto.statut());
        }
        if (dto.vehiculeId() != null) {
            Vehicule lien = vehiculeRepository.findById(dto.vehiculeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicule", dto.vehiculeId()));
            entity.setVehicule(lien);
        }
        if (dto.clientId() != null) {
            Client lien = clientRepository.findById(dto.clientId())
                    .orElseThrow(() -> new ResourceNotFoundException("Client", dto.clientId()));
            entity.setClient(lien);
        }
    }
}
