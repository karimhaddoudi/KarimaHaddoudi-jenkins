package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.mapper.EntrepriseMapper;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @Mock
    private EntrepriseMapper entrepriseMapper;

    @InjectMocks
    private EntrepriseController controller;

    @Test
    void addEntreprise_shouldMapRequestCallServiceAndReturnResponse() {
        EntrepriseRequest request = new EntrepriseRequest(null, "Esprit", "Ghazela");
        Entreprise entity = new Entreprise();
        EntrepriseResponse response = new EntrepriseResponse(1L, "Esprit", "Ghazela");
        when(entrepriseMapper.toEntity(request)).thenReturn(entity);
        when(entrepriseService.addEntreprise(entity)).thenReturn(entity);
        when(entrepriseMapper.toResponse(entity)).thenReturn(response);

        EntrepriseResponse result = controller.addEntreprise(request);

        assertSame(response, result);
        verify(entrepriseService).addEntreprise(entity);
    }

    @Test
    void getEntrepriseById_shouldReturnMappedResponse() {
        Entreprise entity = new Entreprise();
        EntrepriseResponse response = new EntrepriseResponse(1L, "Esprit", "Ghazela");
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entity);
        when(entrepriseMapper.toResponse(entity)).thenReturn(response);

        assertEquals(response, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises_shouldMapEveryEntreprise() {
        Entreprise entity = new Entreprise();
        EntrepriseResponse response = new EntrepriseResponse(1L, "Esprit", "Ghazela");
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(entity));
        when(entrepriseMapper.toResponse(entity)).thenReturn(response);

        List<EntrepriseResponse> result = controller.getAllEntreprises();

        assertEquals(1, result.size());
        assertSame(response, result.get(0));
    }

    @Test
    void updateAndDelete_shouldDelegateToService() {
        EntrepriseRequest request = new EntrepriseRequest(1L, "Esprit", "Ghazela");
        Entreprise entity = new Entreprise();
        EntrepriseResponse response = new EntrepriseResponse(1L, "Esprit", "Ghazela");
        when(entrepriseMapper.toEntity(request)).thenReturn(entity);
        when(entrepriseService.updateEntreprise(entity)).thenReturn(entity);
        when(entrepriseMapper.toResponse(entity)).thenReturn(response);

        assertSame(response, controller.updateEntreprise(request));
        controller.deleteEntreprise(1L);
        verify(entrepriseService).updateEntreprise(entity);
        verify(entrepriseService).deleteEntreprise(1L);
    }
}
