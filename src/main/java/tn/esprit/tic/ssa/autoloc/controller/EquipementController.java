package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Equipement;
import tn.esprit.tic.ssa.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/equipement")
@CrossOrigin("*")
public class EquipementController {

    @Autowired
    private final IEquipementService equipementService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-equipements"})
    public List<Equipement> retrieveAll() {
        return equipementService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-equipement/{id}", "/{id}"})
    public Equipement retrieve(@PathVariable("id") Long id) {
        return equipementService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-equipement"})
    public Equipement add(@RequestBody Equipement entity) {
        return equipementService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-equipement"})
    public Equipement update(@RequestBody Equipement entity) {
        return equipementService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-equipement/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        equipementService.remove(id);
    }
}
