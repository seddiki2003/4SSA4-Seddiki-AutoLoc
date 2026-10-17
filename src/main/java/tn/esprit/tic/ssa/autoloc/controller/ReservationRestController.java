package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
@CrossOrigin("*")
@Tag(name = "Reservation Management", description = "Endpoints pour la gestion des réservations (CRUD)")
public class ReservationRestController {

    @Autowired
    private final IReservationService reservationService;

    @Operation(summary = "Récupérer toutes les réservations", description = "Retourne la liste complète de toutes les réservations")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des réservations récupérée avec succès")
    })
    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-reservations"})
    public List<Reservation> retrieveAll() {
        return reservationService.retrieveAll();
    }

    @Operation(summary = "Récupérer une réservation par son ID", description = "Recherche et retourne une réservation spécifique selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Réservation trouvée avec succès"),
            @ApiResponse(responseCode = "404", description = "Réservation non trouvée pour l'ID spécifié")
    })
    @GetMapping({"/retrieve/{id}", "/retrieve-reservation/{id}", "/{id}"})
    public Reservation retrieve(@PathVariable("id") Long id) {
        return reservationService.retrieve(id);
    }

    @Operation(summary = "Ajouter une nouvelle réservation", description = "Crée et enregistre une nouvelle réservation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Réservation ajoutée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données de la réservation invalides")
    })
    @PostMapping({"", "/", "/add", "/add-reservation"})
    public Reservation add(@RequestBody Reservation entity) {
        return reservationService.add(entity);
    }

    @Operation(summary = "Mettre à jour une réservation", description = "Modifie une réservation existante")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Réservation mise à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Réservation non trouvée")
    })
    @PutMapping({"", "/", "/update", "/update-reservation"})
    public Reservation update(@RequestBody Reservation entity) {
        return reservationService.update(entity);
    }

    @Operation(summary = "Supprimer une réservation", description = "Supprime une réservation selon son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Réservation supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Réservation non trouvée")
    })
    @DeleteMapping({"/remove/{id}", "/remove-reservation/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        reservationService.remove(id);
    }
}
