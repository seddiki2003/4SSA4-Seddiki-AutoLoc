package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.domain.StatutVehicule;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.dto.VehiculeDTO;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.mapper.VehiculeMapper;
import tn.esprit.tic.ssa.autoloc.repository.AgenceRepository;
import tn.esprit.tic.ssa.autoloc.repository.EquipementRepository;
import tn.esprit.tic.ssa.autoloc.repository.VehiculeRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implémentation du service Véhicule : travaille exclusivement avec des DTO
 * (les entités JPA ne sortent jamais de la couche service).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VehiculeService implements IVehiculeService {

    private static final String RESSOURCE = "Véhicule";

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public List<VehiculeDTO> retrieveAll() {
        return vehiculeRepository.findAll().stream().map(vehiculeMapper::toDto).toList();
    }

    @Override
    public VehiculeDTO retrieve(Long id) {
        return vehiculeMapper.toDto(ServiceUtils.findOrThrow(vehiculeRepository, id, RESSOURCE));
    }

    @Override
    @Transactional
    public VehiculeDTO add(VehiculeDTO dto) {
        Vehicule entity = vehiculeMapper.toEntity(dto);
        if (entity.getStatut() == null) {
            entity.setStatut(StatutVehicule.DISPONIBLE);
        }
        resolveRelations(dto, entity);
        return vehiculeMapper.toDto(vehiculeRepository.save(entity));
    }

    @Override
    @Transactional
    public VehiculeDTO update(VehiculeDTO dto) {
        Long id = ServiceUtils.requireId(dto.idVehicule(), RESSOURCE);
        Vehicule entity = ServiceUtils.findOrThrow(vehiculeRepository, id, RESSOURCE);
        vehiculeMapper.updateEntity(dto, entity);
        resolveRelations(dto, entity);
        return vehiculeMapper.toDto(vehiculeRepository.save(entity));
    }

    @Override
    @Transactional
    public void remove(Long id) {
        ServiceUtils.checkExists(vehiculeRepository, id, RESSOURCE);
        vehiculeRepository.deleteById(id);
    }

    private void resolveRelations(VehiculeDTO dto, Vehicule entity) {
        entity.setAgence(ServiceUtils.findOptional(agenceRepository, dto.idAgence(), "Agence"));
        if (dto.idEquipements() != null) {
            Set<Long> ids = new HashSet<>(dto.idEquipements());
            List<Equipement> equipements = equipementRepository.findAllById(ids);
            if (equipements.size() != ids.size()) {
                throw new ResourceNotFoundException("Équipement", ids);
            }
            entity.setEquipements(new ArrayList<>(equipements));
        }
    }
}
