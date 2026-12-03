package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("contrat")
@Tag(name = "gestion des contrats", description ="crud" )

public class contratController {
    private final IContratService contratService;
    @Operation(summary = "ajouter un contrat")
    @PostMapping
    public Contrat ajouter(@RequestBody Contrat objet) {
        return contratService.ajouter(objet);
    }
    @Operation(summary = "Modifier un contrat")
    @PutMapping
    public Contrat modifier(@RequestBody Contrat objet) {
        return contratService.modifier(objet);

    }

    @Operation(summary = "Afficher un contrat")
    @GetMapping
    public List<Contrat>getAll() {
        return contratService.recupererTous();
    }

    @GetMapping("/getById/{idContrat}")
    public Contrat getById(@PathVariable Long idContrat) {
        return contratService.recupererParId(idContrat);
    }
    @Operation(summary = "Supprimer un contrat")
    @DeleteMapping("/{idContrat}")
    public void supprimer(@PathVariable Long idContrat) {
        contratService.supprimer(idContrat);
    }
}
