package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import java.util.List;
import java.math.BigDecimal;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    // Scénario 1
    List<Vehicule> findByMarque(String marque);

    // Scénario 5
    List<Vehicule> findByMarqueContaining(String texte);

    // Scénario 8
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    // Scénario 17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);
}
