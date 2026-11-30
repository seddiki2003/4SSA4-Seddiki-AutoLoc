package tn.esprit.tic.ssa.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.tic.ssa.autoloc.dto.ContratEcheanceDTO;
import tn.esprit.tic.ssa.autoloc.service.ContratSchedulerService;
import tn.esprit.tic.ssa.autoloc.service.VehiculeSchedulerService;

import java.util.List;
import java.util.Map;

import static tn.esprit.tic.ssa.autoloc.controller.ApiConstants.OK;

/**
 * Déclenchement manuel des traitements planifiés.
 *
 * <p>Les traitements s'exécutent automatiquement via {@code @Scheduled} ; ces endpoints
 * servent uniquement à les lancer à la demande pour les tests et la démonstration,
 * sans attendre l'heure programmée.</p>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/scheduler")
@Tag(name = "Scheduler Management", description = "Déclenchement manuel des traitements planifiés (tests / démonstration)")
public class SchedulerRestController {

    private final ContratSchedulerService contratSchedulerService;
    private final VehiculeSchedulerService vehiculeSchedulerService;

    @Operation(summary = "Contrats arrivant à échéance sous 48 heures",
            description = "Exécute immédiatement le traitement planifié du lundi au vendredi à 7h00")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Liste des contrats arrivant à échéance")
    })
    @PostMapping({"/contrats-echeance", "/contrats-echeance/"})
    public List<ContratEcheanceDTO> contratsArrivantAEcheance() {
        return contratSchedulerService.identifierContratsArrivantAEcheance().stream()
                .map(contrat -> {
                    var reservation = contrat.getReservation();
                    var client = reservation != null ? reservation.getClient() : null;
                    var vehicule = reservation != null ? reservation.getVehicule() : null;
                    return new ContratEcheanceDTO(
                            contrat.getIdContrat(),
                            reservation != null ? reservation.getIdReservation() : null,
                            reservation != null ? reservation.getDateFin() : null,
                            contrat.getMontantTotal(),
                            client != null ? client.getNom() + " " + client.getPrenom() : "non renseigné",
                            vehicule != null ? vehicule.getImmatriculation() : "non renseigné");
                })
                .toList();
    }

    @Operation(summary = "Clôturer les locations terminées",
            description = "Exécute immédiatement le traitement planifié quotidien de 1h00 : "
                    + "réservations passées à TERMINEE et véhicules remis à DISPONIBLE")
    @ApiResponses({
            @ApiResponse(responseCode = OK, description = "Nombre de locations clôturées")
    })
    @PostMapping({"/cloturer-locations", "/cloturer-locations/"})
    public Map<String, Object> cloturerLocationsTerminees() {
        int nombre = vehiculeSchedulerService.cloturerLocationsTerminees();
        return Map.of(
                "locationsCloturees", nombre,
                "message", nombre == 0
                        ? "Aucune location à clôturer"
                        : nombre + " location(s) clôturée(s) et véhicule(s) remis à DISPONIBLE");
    }
}
