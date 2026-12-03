package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouter(Vehicule objet);
    Vehicule modifier(Long id, Vehicule objet);
    List<Vehicule> recupererTous();
    Vehicule recupererParId(Long id);
    void supprimer(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);

    List<Vehicule> rechercherMarqueContient(String texte);

    List<Vehicule> rechercherTarifSuperieur100();

    List<Vehicule> rechercherMarqueDisponible(String marque);

    List<Vehicule> rechercherDisponiblesTries();
}
