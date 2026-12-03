package tn.esprit.autoloc.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import org.springframework.scheduling.annotation.Scheduled;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


import java.util.List;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;

    public VehiculeServiceImpl(IVehiculeRepository vehiculeRepository, IEquipementRepository equipementRepository) {
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    public Vehicule ajouter(Vehicule objet) {
        return vehiculeRepository.save(objet);
    }

    @Override
    public Vehicule modifier(Long id, Vehicule objet) {
        objet.setIdVehicule(id);
        return vehiculeRepository.save(objet);
    }

    @Override
    public List<Vehicule> recupererTous() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule recupererParId(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimer(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Véhicule introuvable avec l'id : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Équipement introuvable avec l'id : " + idEquipement));
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Véhicule introuvable avec l'id : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Équipement introuvable avec l'id : " + idEquipement));
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("===== Actualisation des véhicules =====");
        System.out.println("Date et heure : " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("Nombre total de véhicules : " + vehicules.size());
        System.out.println("=======================================");
    }

    @Scheduled(cron = "0 0 9 ? * MON", zone = "Africa/Tunis")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("========== Rapport des véhicules ==========");
        System.out.println("Date et heure : " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("Nombre total de véhicules : " + vehicules.size());
        System.out.println("===========================================");
    }

    // Scénario 1
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // Scénario 5
    @Override
    public List<Vehicule> rechercherMarqueContient(String texte) {
        return vehiculeRepository.findByMarqueContaining(texte);
    }

    // Scénario 8
    @Override
    public List<Vehicule> rechercherTarifSuperieur100() {
        return vehiculeRepository
                .findByTarifJournalierGreaterThan(
                        BigDecimal.valueOf(100));
    }

    // Scénario 11
    @Override
    public List<Vehicule> rechercherMarqueDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(
                marque, StatutVehicule.DISPONIBLE);
    }

    // Scénario 17
    @Override
    public List<Vehicule> rechercherDisponiblesTries() {
        return vehiculeRepository
                .findByStatutOrderByTarifJournalierAsc(
                        StatutVehicule.DISPONIBLE);
    }
}
