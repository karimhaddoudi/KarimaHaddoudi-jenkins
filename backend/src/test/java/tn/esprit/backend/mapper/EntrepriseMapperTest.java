package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EntrepriseMapperTest {
    private final EntrepriseMapper mapper = new EntrepriseMapper();

    @Test
    void shouldMapRequestAndResponse() {
        EntrepriseRequest request = new EntrepriseRequest(1L, "Esprit", "Ghazela");
        Entreprise entity = mapper.toEntity(request);
        EntrepriseResponse response = mapper.toResponse(entity);

        assertEquals(1L, entity.getId());
        assertEquals("Esprit", entity.getNom());
        assertEquals("Ghazela", entity.getAdresse());
        assertEquals(1L, response.getId());
        assertEquals("Esprit", response.getNom());
        assertEquals("Ghazela", response.getAdresse());
    }

    @Test
    void shouldReturnNullForNullEntreprise() {
        assertNull(mapper.toResponse(null));
    }
}
