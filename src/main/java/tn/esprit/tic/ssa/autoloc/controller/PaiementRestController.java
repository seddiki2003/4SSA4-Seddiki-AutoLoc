package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/paiement")
@CrossOrigin("*")
@Tag(name = "Paiement Management", description = "Endpoints pour la gestion des paiements (CRUD)")
public class PaiementRestController {

    @Autowired
    private final IPaiementService paiementService;

    @Operation(summary = "Récupérer tous les paiements", description = "Retourne la liste complète de tous les paiements enregistrés")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des paiements récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-paiements"})
    public List<Paiement> retrieveAll() {
        return paiementService.retrieveAll();
    }

    @Operation(summary = "Récupérer un paiement par son ID", description = "Recherche et retourne un paiement spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paiement trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Paiement non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-paiement/{id}", "/{id}"})
    public Paiement retrieve(@PathVariable("id") Long id) {
        return paiementService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouveau paiement", description = "Enregistre un nouveau paiement")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paiement ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données du paiement invalides")
    })
    @PostMapping({"", "/", "/add", "/add-paiement"})
    public Paiement add(@RequestBody Paiement entity) {
        return paiementService.add(entity);
    }

    @Operation(summary = "Mettre à jour un paiement", description = "Modifie un paiement existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paiement mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Paiement non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-paiement"})
    public Paiement update(@RequestBody Paiement entity) {
        return paiementService.update(entity);
    }

    @Operation(summary = "Supprimer un paiement", description = "Supprime un paiement selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paiement supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Paiement non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-paiement/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        paiementService.remove(id);
    }
}
