package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl service;

    @Test
    void testAdd() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(item)).thenReturn(item);
        assertSame(item, service.addProjetDetaille(item));
    }

    @Test
    void testUpdate() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(item)).thenReturn(item);
        assertSame(item, service.updateProjetDetaille(item));
    }

    @Test
    void testDelete() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void testGetById() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(item));
        assertSame(item, service.getProjetDetailleById(1L));
    }

    @Test
    void testNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(1L));
    }

    @Test
    void testGetAll() {
        List<ProjetDetaille> items = List.of(mock(ProjetDetaille.class));
        when(projetDetailleRepository.findAll()).thenReturn(items);
        assertEquals(items, service.getAllProjetsDetailles());
    }

    @Test
    void testGetDetailsByProjet() {
        List<ProjetDetaille> details =
                List.of(mock(ProjetDetaille.class));

        when(projetDetailleRepository.findByProjetId(1L))
                .thenReturn(details);

        assertEquals(details, service.getProjetDetaillesByProjet(1L));
    }

    @Test
    void testAssignDetailToProjet() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        Projet projet = mock(Projet.class);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail))
                .thenReturn(detail);

        assertSame(detail, service.assignProjetDetailleToProjet(1L, 2L));
        verify(detail).setProjet(projet);
    }
}
