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
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.EmployeDTO;
import tn.esprit.tic.ssa.autoloc.mapper.EmployeMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IEmployeService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employe")
@Tag(name = "Employe Management", description = "Endpoints pour la gestion des employés (CRUD)")
public class EmployeRestController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Récupérer tous les employés", description = "Retourne la liste complète de tous les employés")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des employés récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-employes"})
    public List<Employe> retrieveAll() {
        return employeService.retrieveAll();
    }

    @Operation(summary = "Récupérer un employé par son ID", description = "Recherche et retourne un employé spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Employé trouvé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Employé non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-employe/{id}", BY_ID})
    public Employe retrieve(@PathVariable("id") Long id) {
        return employeService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouvel employé", description = "Crée et enregistre un nouvel employé")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Employé ajouté avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données de l'employé invalides")
    })
    @PostMapping({"", "/", "/add", "/add-employe"})
    public Employe add(@Valid @RequestBody EmployeDTO dto) {
        return employeService.add(employeMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour un employé", description = "Modifie les informations d'un employé existant")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Employé mis à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Employé non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-employe"})
    public Employe update(@Valid @RequestBody EmployeDTO dto) {
        if (dto.idEmploye() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Employe entity = employeService.retrieve(dto.idEmploye());
        employeMapper.updateEntity(dto, entity);
        return employeService.update(entity);
    }

    @Operation(summary = "Supprimer un employé", description = "Supprime un employé selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Employé supprimé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Employé non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-employe/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        employeService.remove(id);
    }
}
