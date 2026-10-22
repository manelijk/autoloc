package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("maintenance")
public class MaintenanceController {
    private final IMaintenanceService maintenanceService;

    @PostMapping
    public Maintenance ajouter(@RequestBody Maintenance objet) {
        return maintenanceService.ajouter(objet);
    }

    @PutMapping
    public Maintenance modifier(@RequestBody Maintenance objet) {
        return maintenanceService.modifier(objet.getIdMaintenance(), objet);
    }

    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceService.recupererTous();
    }

    @GetMapping("/getById/{idMaintenance}")
    public Maintenance getById(@PathVariable Long idMaintenance) {
        return maintenanceService.recupererParId(idMaintenance);
    }

    @DeleteMapping("/{idMaintenance}")
    public void supprimer(@PathVariable Long idMaintenance) {
        maintenanceService.supprimer(idMaintenance);
    }
}
