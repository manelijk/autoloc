package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("paiement")
public class PaiementController {
    private final IPaiementService paiementService;

    @PostMapping
    public Paiement ajouter(@RequestBody Paiement objet) {
        return paiementService.ajouter(objet);
    }

    @PutMapping
    public Paiement modifier(@RequestBody Paiement objet) {
        return paiementService.modifier(objet.getIdPaiement(), objet);
    }

    @GetMapping
    public List<Paiement> getAll() {
        return paiementService.recupererTous();
    }

    @GetMapping("/getById/{idPaiement}")
    public Paiement getById(@PathVariable Long idPaiement) {
        return paiementService.recupererParId(idPaiement);
    }

    @DeleteMapping("/{idPaiement}")
    public void supprimer(@PathVariable Long idPaiement) {
        paiementService.supprimer(idPaiement);
    }
}
