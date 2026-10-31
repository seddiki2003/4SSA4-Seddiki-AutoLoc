package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.dto.ClientDTO;

import java.util.List;

public interface IClientService {

    List<ClientDTO> retrieveAll();

    ClientDTO retrieve(Long id);

    ClientDTO add(ClientDTO dto);

    ClientDTO update(ClientDTO dto);

    void remove(Long id);

    List<ClientDTO> addAll(List<ClientDTO> dtos);
}
