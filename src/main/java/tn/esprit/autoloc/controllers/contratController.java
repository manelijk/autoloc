package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("contrat")

public class contratController {
    private final IContratService contratService;
    @PostMapping
    public Contrat ajouter(@RequestBody Contrat objet) {
        return contratService.ajouter(objet);
    }
    @PutMapping
    public Contrat modifier(@RequestBody Contrat objet) {
        return contratService.modifier(objet);

    }

    @GetMapping
    public List<Contrat>getAll() {
        return contratService.recupererTous();
    }

    @GetMapping("/getById/{idContrat}")
    public Contrat getById(@PathVariable Long idContrat) {
        return contratService.recupererParId(idContrat);
    }

    @DeleteMapping("/{idContrat}")
    public void supprimer(@PathVariable Long idContrat) {
        contratService.supprimer(idContrat);
    }
}
