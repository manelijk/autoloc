package tn.esprit.autoloc.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;

    public AgenceServiceImpl(IAgenceRepository agenceRepository, IVehiculeRepository vehiculeRepository) {
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    public Agence ajouter(Agence objet) {
        return agenceRepository.save(objet);
    }

    @Override
    public Agence modifier(Long id, Agence objet) {
        objet.setIdAgence(id);
        return agenceRepository.save(objet);
    }

    @Override
    public List<Agence> recupererTous() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence recupererParId(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimer(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        Agence savedAgence = agenceRepository.save(agence);
        if (savedAgence.getVehicules() != null) {
            for (Vehicule v : savedAgence.getVehicules()) {
                v.setAgence(savedAgence);
                vehiculeRepository.save(v);
            }
        }
        return savedAgence;
    }

    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        System.out.println("===== Suivi des agences =====");
        System.out.println("Date et heure : " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("Nombre total d'agences : " + agences.size());
        System.out.println("=============================");
    }
}
