package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouter(@RequestBody Vehicule objet) {
        return vehiculeService.ajouter(objet);
    }

    @PutMapping
    public Vehicule modifier(@RequestBody Vehicule objet) {
        return vehiculeService.modifier(objet.getIdVehicule(), objet);
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.recupererTous();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getById(@PathVariable Long idVehicule) {
        return vehiculeService.recupererParId(idVehicule);
    }

    @DeleteMapping("/{idVehicule}")
    public void supprimer(@PathVariable Long idVehicule) {
        vehiculeService.supprimer(idVehicule);
    }
}
