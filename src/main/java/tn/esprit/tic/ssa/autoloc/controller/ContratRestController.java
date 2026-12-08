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
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.ContratDTO;
import tn.esprit.tic.ssa.autoloc.mapper.ContratMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IContratService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/contrat")
@Tag(name = "Contrat Management", description = "Endpoints pour la gestion des contrats de location (CRUD)")
public class ContratRestController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @Operation(summary = "Récupérer tous les contrats", description = "Retourne la liste complète de tous les contrats")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des contrats récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-contrats"})
    public List<Contrat> retrieveAll() {
        return contratService.retrieveAll();
    }

    @Operation(summary = "Récupérer un contrat par son ID", description = "Recherche et retourne un contrat spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Contrat trouvé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Contrat non trouvé pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-contrat/{id}", BY_ID})
    public Contrat retrieve(@PathVariable("id") Long id) {
        return contratService.retrieve(id);
    }

    @Operation(summary = "Ajouter un nouveau contrat", description = "Crée et enregistre un nouveau contrat")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Contrat ajouté avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données du contrat invalides")
    })
    @PostMapping({"", "/", "/add", "/add-contrat"})
    public Contrat add(@Valid @RequestBody ContratDTO dto) {
        return contratService.add(contratMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour un contrat", description = "Modifie un contrat existant")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Contrat mis à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Contrat non trouvé")
    })
    @PutMapping({"", "/", "/update", "/update-contrat"})
    public Contrat update(@Valid @RequestBody ContratDTO dto) {
        if (dto.idContrat() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Contrat entity = contratService.retrieve(dto.idContrat());
        contratMapper.updateEntity(dto, entity);
        return contratService.update(entity);
    }

    @Operation(summary = "Supprimer un contrat", description = "Supprime un contrat selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Contrat supprimé avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Contrat non trouvé")
    })
    @DeleteMapping({"/remove/{id}", "/remove-contrat/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        contratService.remove(id);
    }
}
