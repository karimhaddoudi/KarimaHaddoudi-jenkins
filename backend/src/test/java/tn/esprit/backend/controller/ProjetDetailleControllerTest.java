package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetDetailleResponse;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.mapper.ProjetDetailleMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock private IProjetDetailleService service;
    @Mock private ProjetDetailleMapper mapper;
    @InjectMocks private ProjetDetailleController controller;

    @Test
    void addAndUpdate_shouldDelegateAndMapResponse() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(null, "API", "Java", 1000.0,
                LocalDate.of(2026, 1, 10), null);
        ProjetDetaille entity = new ProjetDetaille();
        ProjetDetailleResponse response = new ProjetDetailleResponse(1L, "API", "Java", 1000.0,
                LocalDate.of(2026, 1, 10), null);
        when(mapper.toEntity(request)).thenReturn(entity);
        when(service.addProjetDetaille(entity)).thenReturn(entity);
        when(service.updateProjetDetaille(entity)).thenReturn(entity);
        when(mapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.addProjetDetaille(request));
        assertSame(response, controller.updateProjetDetaille(request));
        verify(service).addProjetDetaille(entity);
        verify(service).updateProjetDetaille(entity);
    }

    @Test
    void getAndAssignmentMethods_shouldMapResponses() {
        ProjetDetaille entity = new ProjetDetaille();
        ProjetDetailleResponse response = new ProjetDetailleResponse(1L, "API", "Java", 1000.0,
                LocalDate.of(2026, 1, 10), null);
        when(service.getProjetDetailleById(1L)).thenReturn(entity);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(entity));
        when(service.getProjetDetaillesByProjet(7L)).thenReturn(List.of(entity));
        when(service.assignProjetDetailleToProjet(1L, 7L)).thenReturn(entity);
        when(mapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.getProjetDetailleById(1L));
        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(1, controller.getProjetDetaillesByProjet(7L).size());
        assertSame(response, controller.assignProjetDetailleToProjet(1L, 7L));

        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}
