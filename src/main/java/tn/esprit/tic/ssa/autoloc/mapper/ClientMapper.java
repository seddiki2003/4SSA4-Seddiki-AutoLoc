package tn.esprit.tic.ssa.autoloc.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.dto.ClientDTO;

/**
 * Conversion Client (entité JPA) <-> ClientDTO.
 * Les associations (ids des entités liées) sont résolues dans la couche service.
 */
@Component
public class ClientMapper {

    public ClientDTO toDto(Client entity) {
        if (entity == null) {
            return null;
        }
        return new ClientDTO(
                entity.getIdClient(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getEmail(),
                entity.getTelephone(),
                entity.getNumPermis(),
                entity.getDateInscription()
        );
    }

    public Client toEntity(ClientDTO dto) {
        if (dto == null) {
            return null;
        }
        Client entity = new Client();
        updateEntity(dto, entity);
        return entity;
    }

    /**
     * Copie les champs simples du DTO dans une entité existante (utilisé pour la mise à jour).
     */
    public void updateEntity(ClientDTO dto, Client entity) {
        entity.setNom(dto.nom());
        entity.setPrenom(dto.prenom());
        entity.setEmail(dto.email());
        entity.setTelephone(dto.telephone());
        entity.setNumPermis(dto.numPermis());
        if (dto.dateInscription() != null) {
            entity.setDateInscription(dto.dateInscription());
        }
    }
}
