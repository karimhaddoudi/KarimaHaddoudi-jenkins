package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_shouldSaveAndReturnProjetDetaille() {
        ProjetDetaille detail = ProjetDetaille.builder().description("API backend").build();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void getProjetDetailleById_shouldReturnNullWhenNotFound() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnMatchingDetails() {
        ProjetDetaille detail = ProjetDetaille.builder()
                .id(1L)
                .description("API backend")
                .technologie("Spring Boot")
                .coutProvisoire(1500.0)
                .dateDebut(LocalDate.of(2026, 1, 10))
                .build();
        when(projetDetailleRepository.findByProjetId(7L)).thenReturn(List.of(detail));

        List<ProjetDetaille> result = projetDetailleService.getProjetDetaillesByProjet(7L);

        assertEquals(1, result.size());
        assertEquals("Spring Boot", result.get(0).getTechnologie());
    }

    @Test
    void assignProjetDetailleToProjet_shouldAssignAndSave() {
        Projet projet = Projet.builder().id(7L).sujet("Migration").build();
        ProjetDetaille detail = ProjetDetaille.builder().id(3L).description("API backend").build();
        when(projetDetailleRepository.findById(3L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(3L, 7L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void assignProjetDetailleToProjet_shouldUseExistingNullBehaviorWhenProjetNotFound() {
        ProjetDetaille detail = ProjetDetaille.builder().id(3L).build();
        when(projetDetailleRepository.findById(3L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(3L, 99L);

        assertNull(result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
