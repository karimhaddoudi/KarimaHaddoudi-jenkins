package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.EquipeResponse;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EquipeMapperTest {
    private final EquipeMapper mapper = new EquipeMapper();

    @Test
    void shouldMapRequestAndResponseWithEntreprise() {
        EquipeRequest request = new EquipeRequest(1L, "Backend", "Java", null);
        Equipe entity = mapper.toEntity(request);
        entity.setEntreprise(Entreprise.builder().id(5L).nom("Esprit").build());

        EquipeResponse response = mapper.toResponse(entity);

        assertEquals("Backend", entity.getNom());
        assertEquals("Java", entity.getSpecialite());
        assertEquals(5L, response.getEntreprise().getId());
        assertEquals("Esprit", response.getEntreprise().getNom());
    }

    @Test
    void shouldMapResponseWithoutEntrepriseAndReturnNullForNullEquipe() {
        Equipe entity = Equipe.builder().id(1L).nom("Frontend").specialite("Angular").build();

        EquipeResponse response = mapper.toResponse(entity);

        assertNull(response.getEntreprise());
        assertNull(mapper.toResponse(null));
    }
}
