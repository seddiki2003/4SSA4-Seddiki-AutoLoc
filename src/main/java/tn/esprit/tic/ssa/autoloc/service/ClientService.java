package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.dto.ClientDTO;
import tn.esprit.tic.ssa.autoloc.mapper.ClientMapper;
import tn.esprit.tic.ssa.autoloc.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Implémentation du service Client : travaille exclusivement avec des DTO
 * (les entités JPA ne sortent jamais de la couche service).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientService implements IClientService {

    private static final String RESSOURCE = "Client";

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientDTO> retrieveAll() {
        return clientRepository.findAll().stream().map(clientMapper::toDto).toList();
    }

    @Override
    public ClientDTO retrieve(Long id) {
        return clientMapper.toDto(ServiceUtils.findOrThrow(clientRepository, id, RESSOURCE));
    }

    @Override
    @Transactional
    public ClientDTO add(ClientDTO dto) {
        Client entity = clientMapper.toEntity(dto);
        if (entity.getDateInscription() == null) {
            entity.setDateInscription(LocalDate.now());
        }
        return clientMapper.toDto(clientRepository.save(entity));
    }

    @Override
    @Transactional
    public ClientDTO update(ClientDTO dto) {
        Long id = ServiceUtils.requireId(dto.idClient(), RESSOURCE);
        Client entity = ServiceUtils.findOrThrow(clientRepository, id, RESSOURCE);
        clientMapper.updateEntity(dto, entity);
        return clientMapper.toDto(clientRepository.save(entity));
    }

    @Override
    @Transactional
    public void remove(Long id) {
        ServiceUtils.checkExists(clientRepository, id, RESSOURCE);
        clientRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<ClientDTO> addAll(List<ClientDTO> dtos) {
        List<Client> entities = dtos.stream()
                .map(dto -> {
                    Client entity = clientMapper.toEntity(dto);
                    if (entity.getDateInscription() == null) {
                        entity.setDateInscription(LocalDate.now());
                    }
                    return entity;
                })
                .toList();
        return clientRepository.saveAll(entities).stream().map(clientMapper::toDto).toList();
    }
}
