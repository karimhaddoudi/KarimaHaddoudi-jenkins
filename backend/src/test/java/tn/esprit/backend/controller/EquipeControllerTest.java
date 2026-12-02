package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.EquipeResponse;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.mapper.EquipeMapper;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock private IEquipeService equipeService;
    @Mock private EquipeMapper equipeMapper;
    @InjectMocks private EquipeController controller;

    @Test
    void addEquipe_shouldDelegateAndMapResponse() {
        EquipeRequest request = new EquipeRequest(null, "Backend", "Java", null);
        Equipe entity = new Equipe();
        EquipeResponse response = new EquipeResponse(1L, "Backend", "Java", null);
        when(equipeMapper.toEntity(request)).thenReturn(entity);
        when(equipeService.addEquipe(entity)).thenReturn(entity);
        when(equipeMapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.addEquipe(request));
        verify(equipeService).addEquipe(entity);
    }

    @Test
    void updateGetAndDelete_shouldDelegateToService() {
        EquipeRequest request = new EquipeRequest(1L, "Backend", "Java", null);
        Equipe entity = new Equipe();
        EquipeResponse response = new EquipeResponse(1L, "Backend", "Java", null);
        when(equipeMapper.toEntity(request)).thenReturn(entity);
        when(equipeService.updateEquipe(entity)).thenReturn(entity);
        when(equipeMapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.updateEquipe(request));
        controller.deleteEquipe(1L);
        verify(equipeService).updateEquipe(entity);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getMethods_shouldMapListsAndAssignments() {
        Equipe entity = new Equipe();
        EquipeResponse response = new EquipeResponse(1L, "Backend", "Java", null);
        when(equipeService.getEquipeById(1L)).thenReturn(entity);
        when(equipeService.getAllEquipes()).thenReturn(List.of(entity));
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(entity));
        when(equipeService.assignEquipeToEntreprise(1L, 5L)).thenReturn(entity);
        when(equipeService.assignEquipeToProjet(1L, 7L)).thenReturn(entity);
        when(equipeMapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.getEquipeById(1L));
        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
        assertSame(response, controller.assignEquipeToEntreprise(1L, 5L));
        assertSame(response, controller.assignEquipeToProjet(1L, 7L));
    }
}
