package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository employeRepository;

    @Mock
    private IAgenceRepository agenceRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    private Employe employe;
    private Agence agenceSfax;
    private Agence agenceTunis;

    @BeforeEach
    void setUp() {
        agenceSfax = new Agence(1L, "Agence Sfax", "Sfax", "Av. Habib Bourguiba", "74000000", new ArrayList<>());
        agenceTunis = new Agence(2L, "Agence Tunis", "Tunis", "Av. de Carthage", "71000000", new ArrayList<>());
        employe = new Employe(1L, "Trabelsi", "Rim", RoleEmploye.AGENT, agenceSfax);
    }

    @Test
    void ajouter_devraitSauvegarderEtRetournerEmploye() {
        when(employeRepository.save(employe)).thenReturn(employe);
        Employe result = employeService.ajouter(employe);
        assertEquals(employe, result);
        verify(employeRepository).save(employe);
    }

    @Test
    void modifier_devraitAffecterIdEtSauvegarder() {
        when(employeRepository.save(employe)).thenReturn(employe);
        Employe result = employeService.modifier(1L, employe);
        assertEquals(1L, result.getIdEmploye());
        verify(employeRepository).save(employe);
    }

    @Test
    void recupererTous_devraitRetournerListe() {
        when(employeRepository.findAll()).thenReturn(List.of(employe));
        List<Employe> result = employeService.recupererTous();
        assertEquals(1, result.size());
    }

    @Test
    void recupererParId_devraitRetournerEmployeExistant() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        Employe result = employeService.recupererParId(1L);
        assertNotNull(result);
        assertEquals(1L, result.getIdEmploye());
    }

    @Test
    void recupererParId_devraitRetournerNullSiAbsent() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(employeService.recupererParId(99L));
    }

    @Test
    void supprimer_devraitAppelerDeleteById() {
        employeService.supprimer(1L);
        verify(employeRepository).deleteById(1L);
    }

    // ---- Tests desaffecterEmploye ----

    @Test
    void desaffecterEmploye_devraitMettreAgenceANullEtSauvegarder() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe result = employeService.desaffecterEmploye(1L);

        assertNull(result.getAgence());
        verify(employeRepository).save(employe);
    }

    @Test
    void desaffecterEmploye_devraitLever404SiEmployeIntrouvable() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> employeService.desaffecterEmploye(99L));
        assertEquals(org.springframework.http.HttpStatus.NOT_FOUND, ex.getStatusCode());
    }

    // ---- Tests affecterEmploye ----

    @Test
    void affecterEmploye_devraitAffecterAgenceEtSauvegarder() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agenceTunis));
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe result = employeService.affecterEmploye(1L, 2L);

        assertEquals(agenceTunis, result.getAgence());
        assertEquals("Tunis", result.getAgence().getVille());
        verify(employeRepository).save(employe);
    }

    @Test
    void affecterEmploye_devraitLever404SiEmployeIntrouvable() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> employeService.affecterEmploye(99L, 1L));
        assertEquals(org.springframework.http.HttpStatus.NOT_FOUND, ex.getStatusCode());
    }

    @Test
    void affecterEmploye_devraitLever404SiAgenceIntrouvable() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> employeService.affecterEmploye(1L, 99L));
        assertEquals(org.springframework.http.HttpStatus.NOT_FOUND, ex.getStatusCode());
    }
}
