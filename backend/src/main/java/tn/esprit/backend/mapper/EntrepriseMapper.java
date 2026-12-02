package tn.esprit.backend.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;

@Component
public class EntrepriseMapper {

    public Entreprise toEntity(EntrepriseRequest request) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(request.getId());
        entreprise.setNom(request.getNom());
        entreprise.setAdresse(request.getAdresse());
        return entreprise;
    }

    public EntrepriseResponse toResponse(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }
        return new EntrepriseResponse(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }
}
