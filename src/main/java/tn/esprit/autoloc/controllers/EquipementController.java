package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("equipement")
public class EquipementController {
    private final IEquipementService equipementService;

    @PostMapping
    public Equipement ajouter(@RequestBody Equipement objet) {
        return equipementService.ajouter(objet);
    }

    @PutMapping
    public Equipement modifier(@RequestBody Equipement objet) {
        return equipementService.modifier(objet.getIdEquipement(), objet);
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementService.recupererTous();
    }

    @GetMapping("/getById/{idEquipement}")
    public Equipement getById(@PathVariable Long idEquipement) {
        return equipementService.recupererParId(idEquipement);
    }

    @DeleteMapping("/{idEquipement}")
    public void supprimer(@PathVariable Long idEquipement) {
        equipementService.supprimer(idEquipement);
    }
}
