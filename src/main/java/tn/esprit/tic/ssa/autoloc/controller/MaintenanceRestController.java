package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.MaintenanceDTO;
import tn.esprit.tic.ssa.autoloc.mapper.MaintenanceMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IMaintenanceService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/maintenance")
@Tag(name = "Maintenance Management", description = "Endpoints pour la gestion des maintenances de véhicules (CRUD)")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    @Operation(summary = "Récupérer toutes les maintenances", description = "Retourne la liste complète de toutes les opérations de maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des maintenances récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-maintenances"})
    public List<Maintenance> retrieveAll() {
        return maintenanceService.retrieveAll();
    }

    @Operation(summary = "Récupérer une maintenance par son ID", description = "Recherche et retourne une maintenance spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Maintenance trouvée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Maintenance non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-maintenance/{id}", BY_ID})
    public Maintenance retrieve(@PathVariable("id") Long id) {
        return maintenanceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle maintenance", description = "Crée et enregistre une nouvelle opération de maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Maintenance ajoutée avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données de la maintenance invalides")
    })
    @PostMapping({"", "/", "/add", "/add-maintenance"})
    public Maintenance add(@Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceService.add(maintenanceMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour une maintenance", description = "Modifie une opération de maintenance existante")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Maintenance mise à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Maintenance non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-maintenance"})
    public Maintenance update(@Valid @RequestBody MaintenanceDTO dto) {
        if (dto.idMaintenance() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Maintenance entity = maintenanceService.retrieve(dto.idMaintenance());
        maintenanceMapper.updateEntity(dto, entity);
        return maintenanceService.update(entity);
    }

    @Operation(summary = "Supprimer une maintenance", description = "Supprime une maintenance selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Maintenance supprimée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Maintenance non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-maintenance/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        maintenanceService.remove(id);
    }
}
