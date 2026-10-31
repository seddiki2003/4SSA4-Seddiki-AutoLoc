package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tic.ssa.autoloc.dto.VehiculeDTO;
import tn.esprit.tic.ssa.autoloc.exception.ErrorResponse;
import tn.esprit.tic.ssa.autoloc.service.IVehiculeService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.ADD;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.CONFLICT;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.CREATED;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.ID_POSITIF;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NO_CONTENT;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.REMOVE_BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.RETRIEVE_ALL;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.RETRIEVE_BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.ROOT;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.SLASH;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.UPDATE;

/**
 * Contrôleur REST Véhicule : n'expose que des VehiculeDTO (jamais l'entité JPA).
 * Les erreurs sont traitées par {@link tn.esprit.tic.ssa.autoloc.exception.GlobalExceptionHandler}.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicule")
@Tag(name = "Vehicule Management", description = "Endpoints pour la gestion des véhicules (CRUD)")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Récupérer tous les véhicules", description = "Retourne la liste des véhicules sous forme de DTO")
    @ApiResponse(responseCode = OK, description = "Liste récupérée avec succès")
    @GetMapping({ROOT, SLASH, RETRIEVE_ALL, "/retrieve-all-vehicules"})
    public ResponseEntity<List<VehiculeDTO>> retrieveAll() {
        return ResponseEntity.ok(vehiculeService.retrieveAll());
    }

    @Operation(summary = "Récupérer un véhicule par son ID", description = "Recherche et retourne un véhicule selon son ID")
    @ApiResponse(responseCode = OK, description = "Véhicule trouvé")
    @ApiResponse(responseCode = BAD_REQUEST, description = "ID invalide", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping({RETRIEVE_BY_ID, "/retrieve-vehicule/{id}", BY_ID})
    public ResponseEntity<VehiculeDTO> retrieve(@PathVariable("id") @Positive(message = ID_POSITIF) Long id) {
        return ResponseEntity.ok(vehiculeService.retrieve(id));
    }

    @Operation(summary = "Ajouter un véhicule", description = "Valide les données puis crée un véhicule")
    @ApiResponse(responseCode = CREATED, description = "Véhicule créé avec succès")
    @ApiResponse(responseCode = BAD_REQUEST, description = "Données invalides", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Ressource liée introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = CONFLICT, description = "Contrainte d'unicité violée", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping({ROOT, SLASH, ADD, "/add-vehicule"})
    public ResponseEntity<VehiculeDTO> add(@Valid @RequestBody VehiculeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.add(dto));
    }

    @Operation(summary = "Mettre à jour un véhicule", description = "Modifie un véhicule existant (l'ID est obligatoire dans le corps)")
    @ApiResponse(responseCode = OK, description = "Véhicule mis à jour avec succès")
    @ApiResponse(responseCode = BAD_REQUEST, description = "Données invalides ou ID manquant", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping({ROOT, SLASH, UPDATE, "/update-vehicule"})
    public ResponseEntity<VehiculeDTO> update(@Valid @RequestBody VehiculeDTO dto) {
        return ResponseEntity.ok(vehiculeService.update(dto));
    }

    @Operation(summary = "Supprimer un véhicule", description = "Supprime un véhicule selon son ID")
    @ApiResponse(responseCode = NO_CONTENT, description = "Véhicule supprimé avec succès")
    @ApiResponse(responseCode = NOT_FOUND, description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = CONFLICT, description = "Véhicule encore référencé", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping({REMOVE_BY_ID, "/remove-vehicule/{id}", BY_ID})
    public ResponseEntity<Void> remove(@PathVariable("id") @Positive(message = ID_POSITIF) Long id) {
        vehiculeService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
