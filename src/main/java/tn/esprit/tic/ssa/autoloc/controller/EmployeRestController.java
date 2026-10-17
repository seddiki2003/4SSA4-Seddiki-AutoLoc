package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employe")
@CrossOrigin("*")
@Tag(name = "Employe Management", description = "Endpoints pour la gestion des employés (CRUD)")
public class EmployeRestController {

    @Autowired
    private final IEmployeService employeService;

    @Operation(summary = "Récupérer tous les employés", description = "Retourne la liste complète de tous les employés")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des employés récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-employes"})
    public List<Employe> retrieveAll() {
        return employeService.retrieveAll();
    }

    @Operation(summary = "Récupérer un employé par son ID", description = "Recherche et retourne un employé spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employé trouvé avec succès"),
            @ApiResponse(responseCode = "404", description = "Employé non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-employe/{id}", "/{id}"})
    public Employe retrieve(@PathVariable("id") Long id) {
        return employeService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouvel employé", description = "Crée et enregistre un nouvel employé")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employé ajouté avec succès"),
            @ApiResponse(responseCode = "400", description = "Données de l'employé invalides")
    })
    @PostMapping({"", "/", "/add", "/add-employe"})
    public Employe add(@RequestBody Employe entity) {
        return employeService.add(entity);
    }

    @Operation(summary = "Mettre à jour un employé", description = "Modifie les informations d'un employé existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employé mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Employé non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-employe"})
    public Employe update(@RequestBody Employe entity) {
        return employeService.update(entity);
    }

    @Operation(summary = "Supprimer un employé", description = "Supprime un employé selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employé supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Employé non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-employe/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        employeService.remove(id);
    }
}
