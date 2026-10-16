package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Vehicule;
import tn.esprit.tic.ssa.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@CrossOrigin("*")
public class VehiculeController {

    @Autowired
    private final IVehiculeService vehiculeService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-vehicules"})
    public List<Vehicule> retrieveAll() {
        return vehiculeService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-vehicule/{id}", "/{id}"})
    public Vehicule retrieve(@PathVariable("id") Long id) {
        return vehiculeService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-vehicule"})
    public Vehicule add(@RequestBody Vehicule entity) {
        return vehiculeService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-vehicule"})
    public Vehicule update(@RequestBody Vehicule entity) {
        return vehiculeService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-vehicule/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        vehiculeService.remove(id);
    }
}
