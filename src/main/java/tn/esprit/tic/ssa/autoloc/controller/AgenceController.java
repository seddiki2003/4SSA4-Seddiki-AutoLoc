package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Agence;
import tn.esprit.tic.ssa.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
@CrossOrigin("*")
public class AgenceController {

    @Autowired
    private final IAgenceService agenceService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-agences"})
    public List<Agence> retrieveAll() {
        return agenceService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-agence/{id}", "/{id}"})
    public Agence retrieve(@PathVariable("id") Long id) {
        return agenceService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-agence"})
    public Agence add(@RequestBody Agence entity) {
        return agenceService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-agence"})
    public Agence update(@RequestBody Agence entity) {
        return agenceService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-agence/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        agenceService.remove(id);
    }
}
