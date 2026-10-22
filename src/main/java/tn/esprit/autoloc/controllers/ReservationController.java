package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("reservation")
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping
    public Reservation ajouter(@RequestBody Reservation objet) {
        return reservationService.ajouter(objet);
    }

    @PutMapping
    public Reservation modifier(@RequestBody Reservation objet) {
        return reservationService.modifier(objet.getIdReservation(), objet);
    }

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.recupererTous();
    }

    @GetMapping("/getById/{idReservation}")
    public Reservation getById(@PathVariable Long idReservation) {
        return reservationService.recupererParId(idReservation);
    }

    @DeleteMapping("/{idReservation}")
    public void supprimer(@PathVariable Long idReservation) {
        reservationService.supprimer(idReservation);
    }
}
