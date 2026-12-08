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
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import jakarta.validation.Valid;
import tn.esprit.tic.ssa.autoloc.dto.ReservationDTO;
import tn.esprit.tic.ssa.autoloc.mapper.ReservationMapper;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.service.IReservationService;

import java.util.List;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BAD_REQUEST;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.BY_ID;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.NOT_FOUND;
import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reservation")
@Tag(name = "Reservation Management", description = "Endpoints pour la gestion des réservations (CRUD)")
public class ReservationRestController {

    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;

    @Operation(summary = "Récupérer toutes les réservations", description = "Retourne la liste complète de toutes les réservations")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des réservations récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-reservations"})
    public List<Reservation> retrieveAll() {
        return reservationService.retrieveAll();
    }

    @Operation(summary = "Récupérer une réservation par son ID", description = "Recherche et retourne une réservation spécifique selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Réservation trouvée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Réservation non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-reservation/{id}", BY_ID})
    public Reservation retrieve(@PathVariable("id") Long id) {
        return reservationService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle réservation", description = "Crée et enregistre une nouvelle réservation")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Réservation ajoutée avec succès"),
            @ApiResponse(responseCode = BAD_REQUEST, description = "Données de la réservation invalides")
    })
    @PostMapping({"", "/", "/add", "/add-reservation"})
    public Reservation add(@Valid @RequestBody ReservationDTO dto) {
        return reservationService.add(reservationMapper.toEntity(dto));
    }

    @Operation(summary = "Mettre à jour une réservation", description = "Modifie une réservation existante")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Réservation mise à jour avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Réservation non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-reservation"})
    public Reservation update(@Valid @RequestBody ReservationDTO dto) {
        if (dto.idReservation() == null) {
            throw new InvalidRequestException("L'identifiant est obligatoire pour la mise a jour");
        }
        Reservation entity = reservationService.retrieve(dto.idReservation());
        reservationMapper.updateEntity(dto, entity);
        return reservationService.update(entity);
    }

    @Operation(summary = "Supprimer une réservation", description = "Supprime une réservation selon son ID")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Réservation supprimée avec succès"),
            @ApiResponse(responseCode = NOT_FOUND, description = "Réservation non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-reservation/{id}", BY_ID})
    public void remove(@PathVariable("id") Long id) {
        reservationService.remove(id);
    }
}
