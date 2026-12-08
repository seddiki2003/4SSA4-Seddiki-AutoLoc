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
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.AgenceDTO;
import tn.esprit.tic.ssa.autoloc.mapper.AgenceMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IAgenceService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agence")
@Tag(name = "Agence Management", description = "Endpoints pour la gestion des agences de location (CRUD)")
public class AgenceRestController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    @Operation(summary = "Récupérer toutes les agences", description = "Retourne la liste complète de toutes les agences partenaires")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des agences récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-agences"})
    public List<Agence> retrieveAll() {
        return agenceService.retrieveAll();
    }

    @Operation(summary = "Récupérer une agence par son ID", description = "Recherche et retourne une agence spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Agence trouvée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Agence non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-agence/{id}", BY_ID})
    public Agence retrieve(@PathVariable("id") Long id) {
        return agenceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle agence", description = "Crée et enregistre une nouvelle agence")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Agence ajoutée avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données de l'agence invalides")
    })
    @PostMapping({"", "/", "/add", "/add-agence"})
    public Agence add(@Valid @RequestBody AgenceDTO dto) {
        return agenceService.add(agenceMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour une agence", description = "Modifie les informations d'une agence existante")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Agence mise à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Agence non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-agence"})
    public Agence update(@Valid @RequestBody AgenceDTO dto) {
        if (dto.idAgence() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Agence entity = agenceService.retrieve(dto.idAgence());
        agenceMapper.updateEntity(dto, entity);
        return agenceService.update(entity);
    }

    @Operation(summary = "Supprimer une agence", description = "Supprime une agence selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Agence supprimée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Agence non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-agence/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        agenceService.remove(id);
    }
}
