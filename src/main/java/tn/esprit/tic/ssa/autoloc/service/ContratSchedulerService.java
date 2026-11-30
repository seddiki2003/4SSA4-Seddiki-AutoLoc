package tn.esprit.tic.ssa.autoloc.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;
import tn.esprit.tic.ssa.autoloc.repository.ContratRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Traitement planifié de surveillance des contrats arrivant à échéance.
 *
 * <p>Exécution tous les jours ouvrés (du lundi au vendredi) à 7h00 : le service
 * identifie les contrats dont la location se termine dans les 48 heures afin de
 * permettre la relance du client et la préparation du retour du véhicule.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ContratSchedulerService {

    /** Fenêtre de surveillance exprimée en jours : 48 heures = 2 jours. */
    private static final int DELAI_ECHEANCE_JOURS = 2;

    /** Du lundi au vendredi, à 7h00 (sec min heure jour mois jourSemaine). */
    private static final String CRON_JOURS_OUVRES_7H = "0 0 7 * * MON-FRI";

    private static final String FUSEAU = "Africa/Tunis";

    private final ContratRepository contratRepository;

    /**
     * Identifie les contrats arrivant à échéance sous 48 heures.
     *
     * @return la liste des contrats concernés (également tracée dans les logs)
     */
    @Scheduled(cron = CRON_JOURS_OUVRES_7H, zone = FUSEAU)
    @Transactional(readOnly = true)
    public List<Contrat> identifierContratsArrivantAEcheance() {
        LocalDate aujourdHui = LocalDate.now();
        LocalDate limite = aujourdHui.plusDays(DELAI_ECHEANCE_JOURS);

        List<Contrat> contrats = contratRepository.findContratsArrivantAEcheance(
                aujourdHui, limite, StatutReservation.TERMINEE);

        if (contrats.isEmpty()) {
            log.info("[Scheduler contrats] Aucun contrat n'arrive à échéance entre le {} et le {}",
                    aujourdHui, limite);
            return contrats;
        }

        log.info("[Scheduler contrats] {} contrat(s) arrivent à échéance entre le {} et le {} :",
                contrats.size(), aujourdHui, limite);
        contrats.forEach(this::tracerEcheance);
        return contrats;
    }

    /** Trace une ligne lisible par contrat détecté. */
    private void tracerEcheance(Contrat contrat) {
        Reservation reservation = contrat.getReservation();
        LocalDate dateFin = reservation != null ? reservation.getDateFin() : null;
        log.info("   -> contrat n°{} | fin de location le {} | montant {} | client : {}",
                contrat.getIdContrat(), dateFin, contrat.getMontantTotal(), nomClient(reservation));
    }

    private String nomClient(Reservation reservation) {
        if (reservation == null || reservation.getClient() == null) {
            return "non renseigné";
        }
        Client client = reservation.getClient();
        return client.getNom() + " " + client.getPrenom();
    }
}
