package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.dto.VehiculeDTO;

import java.util.List;

public interface IVehiculeService {

    List<VehiculeDTO> retrieveAll();

    VehiculeDTO retrieve(Long id);

    VehiculeDTO add(VehiculeDTO dto);

    VehiculeDTO update(VehiculeDTO dto);

    void remove(Long id);
}
