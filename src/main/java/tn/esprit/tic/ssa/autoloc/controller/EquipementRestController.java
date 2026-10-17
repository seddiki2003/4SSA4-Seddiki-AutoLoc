package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/equipement")
@CrossOrigin("*")
@Tag(name = "Equipement Management", description = "Endpoints pour la gestion des équipements (CRUD)")
public class EquipementRestController {

    @Autowired
    private final IEquipementService equipementService;

    @Operation(summary = "Récupérer tous les équipements", description = "Retourne la liste complète de tous les équipements")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des équipements récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-equipements"})
    public List<Equipement> retrieveAll() {
        return equipementService.retrieveAll();
    }

    @Operation(summary = "Récupérer un équipement par son ID", description = "Recherche et retourne un équipement spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Équipement non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-equipement/{id}", "/{id}"})
    public Equipement retrieve(@PathVariable("id") Long id) {
        return equipementService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouvel équipement", description = "Crée et enregistre un nouvel équipement")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données de l'équipement invalides")
    })
    @PostMapping({"", "/", "/add", "/add-equipement"})
    public Equipement add(@RequestBody Equipement entity) {
        return equipementService.add(entity);
    }

    @Operation(summary = "Mettre à jour un équipement", description = "Modifie un équipement existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Équipement non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-equipement"})
    public Equipement update(@RequestBody Equipement entity) {
        return equipementService.update(entity);
    }

    @Operation(summary = "Supprimer un équipement", description = "Supprime un équipement selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Équipement supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Équipement non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-equipement/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        equipementService.remove(id);
    }
}
