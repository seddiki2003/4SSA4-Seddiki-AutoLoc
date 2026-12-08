package tn.esprit.tic.ssa.autoloc.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.dto.ContratDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepository;

/**
 * Conversion ContratDTO -> Contrat (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
@RequiredArgsConstructor
public class ContratMapper {

    private final ReservationRepository reservationRepository;

    public Contrat toEntity(ContratDTO dto) {
        if (dto == null) {
            return null;
        }
        Contrat entity = new Contrat();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(ContratDTO dto, Contrat entity) {
        if (dto.dateSignature() != null) {
            entity.setDateSignature(dto.dateSignature());
        }
        if (dto.montantTotal() != null) {
            entity.setMontantTotal(dto.montantTotal());
        }
        entity.setValide(dto.valide());
        if (dto.reservationId() != null) {
            Reservation lien = reservationRepository.findById(dto.reservationId())
                    .orElseThrow(() -> new ResourceNotFoundException("Reservation", dto.reservationId()));
            entity.setReservation(lien);
        }
    }
}
