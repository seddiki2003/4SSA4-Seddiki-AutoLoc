package tn.esprit.tic.ssa.autoloc.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    /**
     * Charge les associations nécessaires au DTO en une seule requête (évite le problème N+1).
     */
    @Override
    @EntityGraph(attributePaths = {"agence", "equipements"})
    List<Vehicule> findAll();
}
