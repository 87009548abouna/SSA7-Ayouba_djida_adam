package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl service;

    @Test
    void testAdd() {
        Projet item = mock(Projet.class);
        when(projetRepository.save(item)).thenReturn(item);
        assertSame(item, service.addProjet(item));
    }

    @Test
    void testUpdate() {
        Projet item = mock(Projet.class);
        when(projetRepository.save(item)).thenReturn(item);
        assertSame(item, service.updateProjet(item));
    }

    @Test
    void testDelete() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetById() {
        Projet item = mock(Projet.class);
        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(item));
        assertSame(item, service.getProjetById(1L));
    }

    @Test
    void testNotFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertNull(service.getProjetById(1L));
    }

    @Test
    void testGetAll() {
        List<Projet> items = List.of(mock(Projet.class));
        when(projetRepository.findAll()).thenReturn(items);
        assertEquals(items, service.getAllProjets());
    }
}
