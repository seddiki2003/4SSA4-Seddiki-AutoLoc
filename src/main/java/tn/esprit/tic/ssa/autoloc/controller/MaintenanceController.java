package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Maintenance;
import tn.esprit.tic.ssa.autoloc.service.IMaintenanceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
@CrossOrigin("*")
public class MaintenanceController {

    @Autowired
    private final IMaintenanceService maintenanceService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-maintenances"})
    public List<Maintenance> retrieveAll() {
        return maintenanceService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-maintenance/{id}", "/{id}"})
    public Maintenance retrieve(@PathVariable("id") Long id) {
        return maintenanceService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-maintenance"})
    public Maintenance add(@RequestBody Maintenance entity) {
        return maintenanceService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-maintenance"})
    public Maintenance update(@RequestBody Maintenance entity) {
        return maintenanceService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-maintenance/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        maintenanceService.remove(id);
    }
}
