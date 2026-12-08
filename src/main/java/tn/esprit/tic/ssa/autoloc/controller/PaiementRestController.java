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
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.PaiementDTO;
import tn.esprit.tic.ssa.autoloc.mapper.PaiementMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IPaiementService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/paiement")
@Tag(name = "Paiement Management", description = "Endpoints pour la gestion des paiements (CRUD)")
public class PaiementRestController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @Operation(summary = "Récupérer tous les paiements", description = "Retourne la liste complète de tous les paiements enregistrés")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des paiements récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-paiements"})
    public List<Paiement> retrieveAll() {
        return paiementService.retrieveAll();
    }

    @Operation(summary = "Récupérer un paiement par son ID", description = "Recherche et retourne un paiement spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Paiement trouvé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Paiement non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-paiement/{id}", BY_ID})
    public Paiement retrieve(@PathVariable("id") Long id) {
        return paiementService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouveau paiement", description = "Enregistre un nouveau paiement")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Paiement ajouté avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données du paiement invalides")
    })
    @PostMapping({"", "/", "/add", "/add-paiement"})
    public Paiement add(@Valid @RequestBody PaiementDTO dto) {
        return paiementService.add(paiementMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour un paiement", description = "Modifie un paiement existant")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Paiement mis à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Paiement non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-paiement"})
    public Paiement update(@Valid @RequestBody PaiementDTO dto) {
        if (dto.idPaiement() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Paiement entity = paiementService.retrieve(dto.idPaiement());
        paiementMapper.updateEntity(dto, entity);
        return paiementService.update(entity);
    }

    @Operation(summary = "Supprimer un paiement", description = "Supprime un paiement selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Paiement supprimé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Paiement non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-paiement/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        paiementService.remove(id);
    }
}
