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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise_shouldSaveAndReturnEntreprise() {
        Entreprise entreprise = Entreprise.builder().nom("Esprit").adresse("Ghazela").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void updateEntreprise_shouldSaveAndReturnEntreprise() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit updated").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseService.updateEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void deleteEntreprise_shouldDeleteById() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_shouldReturnEntrepriseWhenFound() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertSame(entreprise, result);
    }

    @Test
    void getEntrepriseById_shouldReturnNullWhenNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_shouldReturnRepositoryList() {
        List<Entreprise> entreprises = List.of(
                Entreprise.builder().id(1L).nom("Esprit").build(),
                Entreprise.builder().id(2L).nom("Tekup").build()
        );
        when(entrepriseRepository.findAll()).thenReturn(entreprises);

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertEquals(2, result.size());
        assertEquals("Esprit", result.get(0).getNom());
        verify(entrepriseRepository).findAll();
    }
}
