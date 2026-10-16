package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Paiement;
import tn.esprit.tic.ssa.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/paiement")
@CrossOrigin("*")
public class PaiementController {

    @Autowired
    private final IPaiementService paiementService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-paiements"})
    public List<Paiement> retrieveAll() {
        return paiementService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-paiement/{id}", "/{id}"})
    public Paiement retrieve(@PathVariable("id") Long id) {
        return paiementService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-paiement"})
    public Paiement add(@RequestBody Paiement entity) {
        return paiementService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-paiement"})
    public Paiement update(@RequestBody Paiement entity) {
        return paiementService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-paiement/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        paiementService.remove(id);
    }
}
