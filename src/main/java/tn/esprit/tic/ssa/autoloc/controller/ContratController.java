package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Contrat;
import tn.esprit.tic.ssa.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
@CrossOrigin("*")
public class ContratController {

    @Autowired
    private final IContratService contratService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-contrats"})
    public List<Contrat> retrieveAll() {
        return contratService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-contrat/{id}", "/{id}"})
    public Contrat retrieve(@PathVariable("id") Long id) {
        return contratService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-contrat"})
    public Contrat add(@RequestBody Contrat entity) {
        return contratService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-contrat"})
    public Contrat update(@RequestBody Contrat entity) {
        return contratService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-contrat/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        contratService.remove(id);
    }
}
