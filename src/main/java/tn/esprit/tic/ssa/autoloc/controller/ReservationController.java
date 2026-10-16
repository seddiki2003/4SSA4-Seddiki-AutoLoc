package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
@CrossOrigin("*")
public class ReservationController {

    @Autowired
    private final IReservationService reservationService;

    @GetMapping({"", "/", "/retrieve-all", "/retrieve-all-reservations"})
    public List<Reservation> retrieveAll() {
        return reservationService.retrieveAll();
    }

    @GetMapping({"/retrieve/{id}", "/retrieve-reservation/{id}", "/{id}"})
    public Reservation retrieve(@PathVariable("id") Long id) {
        return reservationService.retrieve(id);
    }

    @PostMapping({"", "/", "/add", "/add-reservation"})
    public Reservation add(@RequestBody Reservation entity) {
        return reservationService.add(entity);
    }

    @PutMapping({"", "/", "/update", "/update-reservation"})
    public Reservation update(@RequestBody Reservation entity) {
        return reservationService.update(entity);
    }

    @DeleteMapping({"/remove/{id}", "/remove-reservation/{id}", "/{id}"})
    public void remove(@PathVariable("id") Long id) {
        reservationService.remove(id);
    }
}
