package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.service.IMaintenanceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
@CrossOrigin("*")
@Tag(name = "Maintenance Management", description = "Endpoints pour la gestion des maintenances de véhicules (CRUD)")
public class MaintenanceRestController {

    @Autowired
    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Récupérer toutes les maintenances", description = "Retourne la liste complète de toutes les opérations de maintenance")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des maintenances récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-maintenances"})
    public List<Maintenance> retrieveAll() {
        return maintenanceService.retrieveAll();
    }

    @Operation(summary = "Récupérer une maintenance par son ID", description = "Recherche et retourne une maintenance spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance trouvée avec succès"),
            @ApiResponse(responseCode = "404", description = "Maintenance non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-maintenance/{id}", "/{id}"})
    public Maintenance retrieve(@PathVariable("id") Long id) {
        return maintenanceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle maintenance", description = "Crée et enregistre une nouvelle opération de maintenance")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance ajoutée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données de la maintenance invalides")
    })
    @PostMapping({"", "/", "/add", "/add-maintenance"})
    public Maintenance add(@RequestBody Maintenance entity) {
        return maintenanceService.add(entity);
    }

    @Operation(summary = "Mettre à jour une maintenance", description = "Modifie une opération de maintenance existante")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance mise à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Maintenance non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-maintenance"})
    public Maintenance update(@RequestBody Maintenance entity) {
        return maintenanceService.update(entity);
    }

    @Operation(summary = "Supprimer une maintenance", description = "Supprime une maintenance selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Maintenance non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-maintenance/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        maintenanceService.remove(id);
    }
}
