package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
@CrossOrigin("*")
@Tag(name = "Agence Management", description = "Endpoints pour la gestion des agences de location (CRUD)")
public class AgenceRestController {

    @Autowired
    private final IAgenceService agenceService;

    @Operation(summary = "Récupérer toutes les agences", description = "Retourne la liste complète de toutes les agences partenaires")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des agences récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-agences"})
    public List<Agence> retrieveAll() {
        return agenceService.retrieveAll();
    }

    @Operation(summary = "Récupérer une agence par son ID", description = "Recherche et retourne une agence spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agence trouvée avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-agence/{id}", "/{id}"})
    public Agence retrieve(@PathVariable("id") Long id) {
        return agenceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle agence", description = "Crée et enregistre une nouvelle agence")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agence ajoutée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données de l'agence invalides")
    })
    @PostMapping({"", "/", "/add", "/add-agence"})
    public Agence add(@RequestBody Agence entity) {
        return agenceService.add(entity);
    }

    @Operation(summary = "Mettre à jour une agence", description = "Modifie les informations d'une agence existante")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agence mise à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-agence"})
    public Agence update(@RequestBody Agence entity) {
        return agenceService.update(entity);
    }

    @Operation(summary = "Supprimer une agence", description = "Supprime une agence selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agence supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-agence/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        agenceService.remove(id);
    }
}
