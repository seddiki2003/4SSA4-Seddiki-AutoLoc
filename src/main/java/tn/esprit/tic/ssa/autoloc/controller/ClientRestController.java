package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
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
import tn.esprit.tic.ssa.autoloc.dto.ClientDTO;
import tn.esprit.tic.ssa.autoloc.exception.ErrorResponse;
import tn.esprit.tic.ssa.autoloc.service.IClientService;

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
 * Contrôleur REST Client : n'expose que des ClientDTO (jamais l'entité JPA).
 * Les erreurs sont traitées par {@link tn.esprit.tic.ssa.autoloc.exception.GlobalExceptionHandler}.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/client")
@Tag(name = "Client Management", description = "Endpoints pour la gestion des clients (CRUD)")
public class ClientRestController {

    private final IClientService clientService;

    @Operation(summary = "Récupérer tous les clients", description = "Retourne la liste des clients sous forme de DTO")
    @ApiResponse(responseCode = OK, description = "Liste récupérée avec succès")
    @GetMapping({ROOT, SLASH, RETRIEVE_ALL, "/retrieve-all-clients"})
    public ResponseEntity<List<ClientDTO>> retrieveAll() {
        return ResponseEntity.ok(clientService.retrieveAll());
    }

    @Operation(summary = "Récupérer un client par son ID", description = "Recherche et retourne un client selon son ID")
    @ApiResponse(responseCode = OK, description = "Client trouvé")
    @ApiResponse(responseCode = BAD_REQUEST, description = "ID invalide", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Client introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping({RETRIEVE_BY_ID, "/retrieve-client/{id}", BY_ID})
    public ResponseEntity<ClientDTO> retrieve(@PathVariable("id") @Positive(message = ID_POSITIF) Long id) {
        return ResponseEntity.ok(clientService.retrieve(id));
    }

    @Operation(summary = "Ajouter un client", description = "Valide les données puis crée un client")
    @ApiResponse(responseCode = CREATED, description = "Client créé avec succès")
    @ApiResponse(responseCode = BAD_REQUEST, description = "Données invalides", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Ressource liée introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = CONFLICT, description = "Contrainte d'unicité violée", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping({ROOT, SLASH, ADD, "/add-client"})
    public ResponseEntity<ClientDTO> add(@Valid @RequestBody ClientDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.add(dto));
    }

    @Operation(summary = "Ajouter plusieurs clients", description = "Enregistre une liste de clients en une seule opération")
    @ApiResponse(responseCode = CREATED, description = "Clients ajoutés avec succès")
    @ApiResponse(responseCode = BAD_REQUEST, description = "Au moins un client est invalide", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping({"/add-clients", "/add-all"})
    public ResponseEntity<List<ClientDTO>> addAll(@RequestBody @NotEmpty(message = "La liste des clients ne doit pas être vide") List<@Valid ClientDTO> clients) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.addAll(clients));
    }

    @Operation(summary = "Mettre à jour un client", description = "Modifie un client existant (l'ID est obligatoire dans le corps)")
    @ApiResponse(responseCode = OK, description = "Client mis à jour avec succès")
    @ApiResponse(responseCode = BAD_REQUEST, description = "Données invalides ou ID manquant", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = NOT_FOUND, description = "Client introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping({ROOT, SLASH, UPDATE, "/update-client"})
    public ResponseEntity<ClientDTO> update(@Valid @RequestBody ClientDTO dto) {
        return ResponseEntity.ok(clientService.update(dto));
    }

    @Operation(summary = "Supprimer un client", description = "Supprime un client selon son ID")
    @ApiResponse(responseCode = NO_CONTENT, description = "Client supprimé avec succès")
    @ApiResponse(responseCode = NOT_FOUND, description = "Client introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = CONFLICT, description = "Client encore référencé", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping({REMOVE_BY_ID, "/remove-client/{id}", BY_ID})
    public ResponseEntity<Void> remove(@PathVariable("id") @Positive(message = ID_POSITIF) Long id) {
        clientService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
