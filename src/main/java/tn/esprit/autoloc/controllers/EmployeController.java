package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("employe")
public class EmployeController {
    private final IEmployeService employeService;

    @PostMapping
    public Employe ajouter(@RequestBody Employe objet) {
        return employeService.ajouter(objet);
    }

    @PutMapping
    public Employe modifier(@RequestBody Employe objet) {
        return employeService.modifier(objet.getIdEmploye(), objet);
    }

    @GetMapping
    public List<Employe> getAll() {
        return employeService.recupererTous();
    }

    @GetMapping("/getById/{idEmploye}")
    public Employe getById(@PathVariable Long idEmploye) {
        return employeService.recupererParId(idEmploye);
    }

    @DeleteMapping("/{idEmploye}")
    public void supprimer(@PathVariable Long idEmploye) {
        employeService.supprimer(idEmploye);
    }

    @PutMapping("/{idEmploye}/desaffecter")
    public Employe desaffecter(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public Employe affecter(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}
