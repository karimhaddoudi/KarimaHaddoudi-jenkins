package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.dto.ProjetResponse;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProjetMapperTest {
    private final ProjetMapper mapper = new ProjetMapper();

    @Test
    void shouldMapRequestAndResponse() {
        ProjetRequest request = new ProjetRequest(1L, "Migration");
        Projet entity = mapper.toEntity(request);
        ProjetResponse response = mapper.toResponse(entity);

        assertEquals(1L, entity.getId());
        assertEquals("Migration", entity.getSujet());
        assertEquals(1L, response.getId());
        assertEquals("Migration", response.getSujet());
    }

    @Test
    void shouldReturnNullForNullProjet() {
        assertNull(mapper.toResponse(null));
    }
}
