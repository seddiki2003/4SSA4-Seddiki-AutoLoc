package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Client Management", description = "Endpoints pour la gestion des clients (CRUD)")
public class ClientRestController {

    @Autowired
    private final IClientService clientService;

    @Operation(summary = "Récupérer tous les clients", description = "Retourne la liste complète de tous les clients enregistrés")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des clients récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-clients"})
    public List<Client> retrieveAllClients() {
        return clientService.retrieveAllClients();
    }

    @Operation(summary = "Récupérer un client par son ID", description = "Recherche et retourne un client spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Client non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{idClient}", "/retrieve-client/{idClient}", "/{idClient}"})
    public Client retrieveClient(@PathVariable("idClient") Long idClient) {
        return clientService.retrieveClient(idClient);
    }

    @Operation(summary = "Ajouter un nouveau client", description = "Crée et enregistre un nouveau client dans la base de données")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données du client invalides")
    })
    @PostMapping({"", "/", "/add", "/add-client"})
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @Operation(summary = "Ajouter plusieurs clients", description = "Enregistre une liste de plusieurs clients en une seule opération")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Clients ajoutés avec succès")
    })
    @PostMapping({"/add-clients", "/add-all"})
    public List<Client> addClients(@RequestBody List<Client> clients) {
        return clientService.addClients(clients);
    }

    @Operation(summary = "Mettre à jour un client", description = "Modifie les informations d'un client existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-client"})
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    @Operation(summary = "Supprimer un client", description = "Supprime un client de la base de données selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @DeleteMapping({"/remove/{idClient}", "/remove-client/{idClient}", "/{idClient}"})
    public void removeClient(@PathVariable("idClient") Long idClient) {
        clientService.removeClient(idClient);
    }
}
