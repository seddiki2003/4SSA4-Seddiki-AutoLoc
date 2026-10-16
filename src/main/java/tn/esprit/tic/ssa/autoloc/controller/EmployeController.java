package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Employe;
import tn.esprit.tic.ssa.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employe")
@CrossOrigin("*")
public class EmployeController {

    @Autowired
    private final IEmployeService employeService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-employes"})
    public List<Employe> retrieveAll() {
        return employeService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-employe/{id}", "/{id}"})
    public Employe retrieve(@PathVariable("id") Long id) {
        return employeService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-employe"})
    public Employe add(@RequestBody Employe entity) {
        return employeService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-employe"})
    public Employe update(@RequestBody Employe entity) {
        return employeService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-employe/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        employeService.remove(id);
    }
}
