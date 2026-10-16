package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Client;
import java.util.List;

public interface IClientService {
    List<Client> retrieveAllClients();
    Client addClient(Client c);
    Client updateClient(Client c);
    Client retrieveClient(Long idClient);
    void removeClient(Long idClient);
    List<Client> addClients(List<Client> clients);

    default List<Client> retrieveAll() {
        return retrieveAllClients();
    }

    default Client add(Client entity) {
        return addClient(entity);
    }

    default Client update(Client entity) {
        return updateClient(entity);
    }

    default Client retrieve(Long id) {
        return retrieveClient(id);
    }

    default void remove(Long id) {
        removeClient(id);
    }
}
