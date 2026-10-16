package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
@CrossOrigin("*")
public class ClientController {

    @Autowired
    private final IClientService clientService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-clients"})
    public List<Client> retrieveAllClients() {
        return clientService.retrieveAllClients();
    }

    @GetMapping({"/retrieve/{idClient}", "/retrieve-client/{idClient}", "/{idClient}"})
    public Client retrieveClient(@PathVariable("idClient") Long idClient) {
        return clientService.retrieveClient(idClient);
    }

    @PostMapping({"", "/", "/add", "/add-client"})
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @PostMapping({"/add-clients", "/add-all"})
    public List<Client> addClients(@RequestBody List<Client> clients) {
        return clientService.addClients(clients);
    }

    @PutMapping({"", "/", "/update", "/update-client"})
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @DeleteMapping({"/remove/{idClient}", "/remove-client/{idClient}", "/{idClient}"})
    public void removeClient(@PathVariable("idClient") Long idClient) {
        clientService.removeClient(idClient);
    }
}
