package tn.esprit.backend.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.EquipeResponse;
import tn.esprit.backend.entity.Equipe;

@Component
public class EquipeMapper {

    public Equipe toEntity(EquipeRequest request) {
        Equipe equipe = new Equipe();
        equipe.setId(request.getId());
        equipe.setNom(request.getNom());
        equipe.setSpecialite(request.getSpecialite());
        return equipe;
    }

    public EquipeResponse toResponse(Equipe equipe) {
        if (equipe == null) {
            return null;
        }
        EquipeResponse.EntrepriseSummary entreprise = null;
        if (equipe.getEntreprise() != null) {
            entreprise = new EquipeResponse.EntrepriseSummary(
                    equipe.getEntreprise().getId(), equipe.getEntreprise().getNom());
        }
        return new EquipeResponse(equipe.getId(), equipe.getNom(), equipe.getSpecialite(), entreprise);
    }
}
