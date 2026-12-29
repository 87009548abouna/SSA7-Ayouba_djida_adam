package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl service;

    @Test
    void testAdd() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.save(item)).thenReturn(item);
        assertSame(item, service.addEquipe(item));
    }

    @Test
    void testUpdate() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.save(item)).thenReturn(item);
        assertSame(item, service.updateEquipe(item));
    }

    @Test
    void testDelete() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetById() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(item));
        assertSame(item, service.getEquipeById(1L));
    }

    @Test
    void testNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertNull(service.getEquipeById(1L));
    }

    @Test
    void testGetAll() {
        List<Equipe> items = List.of(mock(Equipe.class));
        when(equipeRepository.findAll()).thenReturn(items);
        assertEquals(items, service.getAllEquipes());
    }

    @Test
    void testGetEquipesByEntreprise() {
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(equipes);
        assertEquals(equipes, service.getEquipesByEntreprise(1L));
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = mock(Equipe.class);
        Entreprise entreprise = mock(Entreprise.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.assignEquipeToEntreprise(1L, 2L));
        verify(equipe).setEntreprise(entreprise);
    }


    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = mock(Equipe.class, RETURNS_DEEP_STUBS);
        Projet projet = mock(Projet.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.assignEquipeToProjet(1L, 2L));
        verify(equipe.getProjets()).add(projet);
    }
}
