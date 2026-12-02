package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetDetailleResponse;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProjetDetailleMapperTest {
    private final ProjetDetailleMapper mapper = new ProjetDetailleMapper();

    @Test
    void shouldMapRequestAndResponseWithProjet() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(1L, "API", "Spring",
                1200.0, LocalDate.of(2026, 2, 1), null);
        ProjetDetaille entity = mapper.toEntity(request);
        entity.setProjet(Projet.builder().id(7L).sujet("Migration").build());

        ProjetDetailleResponse response = mapper.toResponse(entity);

        assertEquals("API", entity.getDescription());
        assertEquals("Spring", entity.getTechnologie());
        assertEquals(7L, response.getProjet().getId());
        assertEquals("Migration", response.getProjet().getSujet());
    }

    @Test
    void shouldMapResponseWithoutProjetAndReturnNullForNullDetail() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("API").build();

        ProjetDetailleResponse response = mapper.toResponse(entity);

        assertNull(response.getProjet());
        assertNull(mapper.toResponse(null));
    }
}
