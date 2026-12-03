package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("client")
@Tag(name = "gestion des client", description ="crud" )

public class ClientController {
    private final IClientService clientService;

    @Operation(summary = "ajouter un client")
    @PostMapping
    public Client ajouter(@RequestBody Client objet) {
        return clientService.ajouter(objet);
    }

    @PutMapping
    public Client modifier(@RequestBody Client objet) {
        return clientService.modifier(objet.getIdClient(), objet);
    }

    @GetMapping
    public List<Client> getAll() {
        return clientService.recupererTous();
    }

    @GetMapping("/getById/{idClient}")
    public Client getById(@PathVariable Long idClient) {
        return clientService.recupererParId(idClient);
    }

    @DeleteMapping("/{idClient}")
    public void supprimer(@PathVariable Long idClient) {
        clientService.supprimer(idClient);
    }
}
