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

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/affecter")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Scénario 1
    @GetMapping("/recherche/marque")
    public List<Vehicule> rechercherParMarque(
            @RequestParam("marque") String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 5
    @GetMapping("/recherche/contient")
    public List<Vehicule> rechercherMarqueContient(
            @RequestParam("texte") String texte) {
        return vehiculeService.rechercherMarqueContient(texte);
    }

    // Scénario 8
    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> rechercherTarifSuperieur100() {
        return vehiculeService.rechercherTarifSuperieur100();
    }

    // Scénario 11
    @GetMapping("/recherche/marque-disponible")
    public List<Vehicule> rechercherMarqueDisponible(
            @RequestParam("marque") String marque) {
        return vehiculeService.rechercherMarqueDisponible(marque);
    }

    // Scénario 17
    @GetMapping("/recherche/disponibles-tries")
    public List<Vehicule> rechercherDisponiblesTries() {
        return vehiculeService.rechercherDisponiblesTries();
    }
}
