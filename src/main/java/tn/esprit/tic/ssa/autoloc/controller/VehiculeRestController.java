package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@CrossOrigin("*")
@Tag(name = "Vehicule Management", description = "Endpoints pour la gestion des véhicules (CRUD)")
public class VehiculeRestController {

    @Autowired
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Récupérer tous les véhicules", description = "Retourne la liste complète de tous les véhicules du parc")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des véhicules récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-vehicules"})
    public List<Vehicule> retrieveAll() {
        return vehiculeService.retrieveAll();
    }

    @Operation(summary = "Récupérer un véhicule par son ID", description = "Recherche et retourne un véhicule spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-vehicule/{id}", "/{id}"})
    public Vehicule retrieve(@PathVariable("id") Long id) {
        return vehiculeService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouveau véhicule", description = "Crée et enregistre un nouveau véhicule dans le parc")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données du véhicule invalides")
    })
    @PostMapping({"", "/", "/add", "/add-vehicule"})
    public Vehicule add(@RequestBody Vehicule entity) {
        return vehiculeService.add(entity);
    }

    @Operation(summary = "Mettre à jour un véhicule", description = "Modifie les caractéristiques d'un véhicule existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-vehicule"})
    public Vehicule update(@RequestBody Vehicule entity) {
        return vehiculeService.update(entity);
    }

    @Operation(summary = "Supprimer un véhicule", description = "Supprime un véhicule du parc selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Véhicule supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-vehicule/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        vehiculeService.remove(id);
    }
}
