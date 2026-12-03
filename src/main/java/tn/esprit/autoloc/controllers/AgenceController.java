package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("agence")
public class AgenceController {
    private final IAgenceService agenceService;

    @PostMapping
    public Agence ajouter(@RequestBody Agence objet) {
        return agenceService.ajouter(objet);
    }

    @PutMapping
    public Agence modifier(@RequestBody Agence objet) {
        return agenceService.modifier(objet.getIdAgence(), objet);
    }

    @GetMapping
    public List<Agence> getAll() {
        return agenceService.recupererTous();
    }

    @GetMapping("/getById/{idAgence}")
    public Agence getById(@PathVariable Long idAgence) {
        return agenceService.recupererParId(idAgence);
    }

    @DeleteMapping("/{idAgence}")
    public void supprimer(@PathVariable Long idAgence) {
        agenceService.supprimer(idAgence);
    }

    @PostMapping("/avec-vehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }
}
