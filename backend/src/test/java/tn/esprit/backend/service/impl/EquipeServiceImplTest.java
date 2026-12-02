package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe_shouldSaveAndReturnEquipe() {
        Equipe equipe = Equipe.builder().nom("Equipe DevOps").specialite("Cloud").build();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void getEquipeById_shouldReturnEquipeWhenFound() {
        Equipe equipe = Equipe.builder().id(1L).nom("Equipe DevOps").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeById_shouldReturnNullWhenNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getEquipesByEntreprise_shouldReturnMatchingEquipes() {
        Equipe equipe = Equipe.builder().id(1L).nom("Equipe Cloud").build();
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));

        List<Equipe> result = equipeService.getEquipesByEntreprise(5L);

        assertEquals(1, result.size());
        assertEquals("Equipe Cloud", result.get(0).getNom());
    }

    @Test
    void assignEquipeToEntreprise_shouldAssignAndSave() {
        Equipe equipe = Equipe.builder().id(1L).nom("Equipe DevOps").build();
        Entreprise entreprise = Entreprise.builder().id(5L).nom("Esprit").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToEntreprise_shouldUseExistingNullBehaviorWhenEntrepriseNotFound() {
        Equipe equipe = Equipe.builder().id(1L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 99L);

        assertNull(result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_shouldAddProjetAndSave() {
        Equipe equipe = Equipe.builder().id(1L).projets(new ArrayList<>()).build();
        Projet projet = Projet.builder().id(7L).sujet("Migration").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 7L);

        assertEquals(1, result.getProjets().size());
        assertSame(projet, result.getProjets().get(0));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_shouldThrowWhenEquipeNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NullPointerException.class,
                () -> equipeService.assignEquipeToProjet(99L, 7L));
    }

    @Test
    void deleteEquipe_shouldDeleteById() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }
}
