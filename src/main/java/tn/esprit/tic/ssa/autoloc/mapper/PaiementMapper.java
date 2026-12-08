package tn.esprit.tic.ssa.autoloc.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.dto.PaiementDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

/**
 * Conversion PaiementDTO -> Paiement (entite JPA).
 * Seuls les champs autorises sont copies : le client HTTP ne peut plus
 * injecter d'associations arbitraires (rule sonar java:S4684).
 */
@Component
@RequiredArgsConstructor
public class PaiementMapper {

    private final ContratRepository contratRepository;

    public Paiement toEntity(PaiementDTO dto) {
        if (dto == null) {
            return null;
        }
        Paiement entity = new Paiement();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs autorises du DTO dans une entite existante (mise a jour).
     */
    public void updateEntity(PaiementDTO dto, Paiement entity) {
        if (dto.montant() != null) {
            entity.setMontant(dto.montant());
        }
        if (dto.datePaiement() != null) {
            entity.setDatePaiement(dto.datePaiement());
        }
        if (dto.modePaiement() != null) {
            entity.setModePaiement(dto.modePaiement());
        }
        if (dto.contratId() != null) {
            Contrat lien = contratRepository.findById(dto.contratId())
                    .orElseThrow(() -> new ResourceNotFoundException("Contrat", dto.contratId()));
            entity.setContrat(lien);
        }
    }
}
