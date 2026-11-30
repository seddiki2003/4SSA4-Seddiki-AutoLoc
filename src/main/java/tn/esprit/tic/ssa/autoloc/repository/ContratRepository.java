package tn.esprit.tic.ssa.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    /**
     * Contrats dont la réservation associée se termine entre {@code debut} et {@code fin}
     * (bornes incluses) et qui ne sont pas déjà clôturés.
     *
     * @param debut        premier jour de la fenêtre de surveillance
     * @param fin          dernier jour de la fenêtre de surveillance
     * @param statutExclu  statut à ignorer (typiquement {@link StatutReservation#TERMINEE})
     */
    @Query("""
            select c from Contrat c
            join c.reservation r
            where r.dateFin between :debut and :fin
              and r.statut <> :statutExclu
            order by r.dateFin asc
            """)
    List<Contrat> findContratsArrivantAEcheance(@Param("debut") LocalDate debut,
                                                @Param("fin") LocalDate fin,
                                                @Param("statutExclu") StatutReservation statutExclu);
}
