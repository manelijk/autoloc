package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IVehiculeRepository vehiculeRepository;

    @InjectMocks
    private AgenceServiceImpl agenceService;

    private Agence agence;

    @BeforeEach
    void setUp() {
        agence = new Agence(1L, "Agence Tunis", "Tunis", "Av. Habib Bourguiba", "71000000", new ArrayList<>());
    }

    @Test
    void ajouter_devraitSauvegarderEtRetournerAgence() {
        when(agenceRepository.save(agence)).thenReturn(agence);
        Agence result = agenceService.ajouter(agence);
        assertEquals(agence, result);
        verify(agenceRepository).save(agence);
    }

    @Test
    void modifier_devraitAffecterIdEtSauvegarder() {
        when(agenceRepository.save(agence)).thenReturn(agence);
        Agence result = agenceService.modifier(1L, agence);
        assertEquals(1L, result.getIdAgence());
        verify(agenceRepository).save(agence);
    }

    @Test
    void recupererTous_devraitRetournerListe() {
        when(agenceRepository.findAll()).thenReturn(List.of(agence));
        List<Agence> result = agenceService.recupererTous();
        assertEquals(1, result.size());
        verify(agenceRepository).findAll();
    }

    @Test
    void recupererParId_devraitRetournerAgenceExistante() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        Agence result = agenceService.recupererParId(1L);
        assertNotNull(result);
        assertEquals(1L, result.getIdAgence());
    }

    @Test
    void recupererParId_devraitRetournerNullSiAbsent() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());
        Agence result = agenceService.recupererParId(99L);
        assertNull(result);
    }

    @Test
    void supprimer_devraitAppelerDeleteById() {
        agenceService.supprimer(1L);
        verify(agenceRepository).deleteById(1L);
    }

    // ---- Test ajouterAgenceEtAffecterVehicules ----

    @Test
    void ajouterAgenceEtAffecterVehicules_devraitEnregistrerAgenceEtVehicules() {
        Vehicule v1 = new Vehicule(null, "SO001AB", "Peugeot", "208",
                CategorieVehicule.CITADINE, new BigDecimal("80.00"), StatutVehicule.DISPONIBLE,
                null, new ArrayList<>());
        Vehicule v2 = new Vehicule(null, "SO002CD", "Volkswagen", "Golf",
                CategorieVehicule.BERLINE, new BigDecimal("120.00"), StatutVehicule.DISPONIBLE,
                null, new ArrayList<>());

        Agence nouvelleAgence = new Agence(null, "Agence Sousse", "Sousse", "Av. de la Liberté", "73000000", new ArrayList<>());
        nouvelleAgence.getVehicules().add(v1);
        nouvelleAgence.getVehicules().add(v2);

        when(agenceRepository.save(nouvelleAgence)).thenReturn(nouvelleAgence);
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(inv -> inv.getArgument(0));

        Agence result = agenceService.ajouterAgenceEtAffecterVehicules(nouvelleAgence);

        assertNotNull(result);
        assertEquals(2, result.getVehicules().size());
        // Vérifier que chaque véhicule a bien la référence à l'agence
        for (Vehicule v : result.getVehicules()) {
            assertEquals(nouvelleAgence, v.getAgence());
        }
        verify(agenceRepository).save(nouvelleAgence);
        verify(vehiculeRepository, times(2)).save(any(Vehicule.class));
    }

    @Test
    void ajouterAgenceEtAffecterVehicules_devraitFonctionnerSansVehicules() {
        Agence nouvelleAgence = new Agence(null, "Agence Sousse", "Sousse", "Av. de la Liberté", "73000000", new ArrayList<>());

        when(agenceRepository.save(nouvelleAgence)).thenReturn(nouvelleAgence);

        Agence result = agenceService.ajouterAgenceEtAffecterVehicules(nouvelleAgence);

        assertNotNull(result);
        assertEquals(0, result.getVehicules().size());
        verify(agenceRepository).save(nouvelleAgence);
        verify(vehiculeRepository, never()).save(any());
    }
}
