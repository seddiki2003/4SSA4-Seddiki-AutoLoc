package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
@CrossOrigin("*")
@Tag(name = "Contrat Management", description = "Endpoints pour la gestion des contrats de location (CRUD)")
public class ContratRestController {

    @Autowired
    private final IContratService contratService;

    @Operation(summary = "Récupérer tous les contrats", description = "Retourne la liste complète de tous les contrats")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des contrats récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-contrats"})
    public List<Contrat> retrieveAll() {
        return contratService.retrieveAll();
    }

    @Operation(summary = "Récupérer un contrat par son ID", description = "Recherche et retourne un contrat spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrat trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Contrat non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-contrat/{id}", "/{id}"})
    public Contrat retrieve(@PathVariable("id") Long id) {
        return contratService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouveau contrat", description = "Crée et enregistre un nouveau contrat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrat ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données du contrat invalides")
    })
    @PostMapping({"", "/", "/add", "/add-contrat"})
    public Contrat add(@RequestBody Contrat entity) {
        return contratService.add(entity);
    }

    @Operation(summary = "Mettre à jour un contrat", description = "Modifie un contrat existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrat mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Contrat non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-contrat"})
    public Contrat update(@RequestBody Contrat entity) {
        return contratService.update(entity);
    }

    @Operation(summary = "Supprimer un contrat", description = "Supprime un contrat selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrat supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Contrat non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-contrat/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        contratService.remove(id);
    }
}
