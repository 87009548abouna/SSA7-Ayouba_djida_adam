package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise,
                entrepriseService.addEntreprise(entreprise));
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise,
                entrepriseService.updateEntreprise(entreprise));
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));

        assertEquals(entreprise,
                entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void testEntrepriseNotFound() {
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(new Entreprise());

        when(entrepriseRepository.findAll())
                .thenReturn(entreprises);

        assertEquals(entreprises,
                entrepriseService.getAllEntreprises());
    }
}
