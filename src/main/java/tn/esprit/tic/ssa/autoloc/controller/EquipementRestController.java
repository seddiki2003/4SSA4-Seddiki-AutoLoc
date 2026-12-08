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
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.EquipementDTO;
import tn.esprit.tic.ssa.autoloc.mapper.EquipementMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IEquipementService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/equipement")
@Tag(name = "Equipement Management", description = "Endpoints pour la gestion des équipements (CRUD)")
public class EquipementRestController {

    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @Operation(summary = "Récupérer tous les équipements", description = "Retourne la liste complète de tous les équipements")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des équipements récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-equipements"})
    public List<Equipement> retrieveAll() {
        return equipementService.retrieveAll();
    }

    @Operation(summary = "Récupérer un équipement par son ID", description = "Recherche et retourne un équipement spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Équipement trouvé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Équipement non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-equipement/{id}", BY_ID})
    public Equipement retrieve(@PathVariable("id") Long id) {
        return equipementService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouvel équipement", description = "Crée et enregistre un nouvel équipement")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Équipement ajouté avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données de l'équipement invalides")
    })
    @PostMapping({"", "/", "/add", "/add-equipement"})
    public Equipement add(@Valid @RequestBody EquipementDTO dto) {
        return equipementService.add(equipementMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour un équipement", description = "Modifie un équipement existant")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Équipement mis à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Équipement non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-equipement"})
    public Equipement update(@Valid @RequestBody EquipementDTO dto) {
        if (dto.idEquipement() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Equipement entity = equipementService.retrieve(dto.idEquipement());
        equipementMapper.updateEntity(dto, entity);
        return equipementService.update(entity);
    }

    @Operation(summary = "Supprimer un équipement", description = "Supprime un équipement selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Équipement supprimé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Équipement non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-equipement/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        equipementService.remove(id);
    }
}
