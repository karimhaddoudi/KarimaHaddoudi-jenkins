package tn.esprit.backend.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetDetailleResponse;
import tn.esprit.backend.entity.ProjetDetaille;

@Component
public class ProjetDetailleMapper {

    public ProjetDetaille toEntity(ProjetDetailleRequest request) {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(request.getId());
        detail.setDescription(request.getDescription());
        detail.setTechnologie(request.getTechnologie());
        detail.setCoutProvisoire(request.getCoutProvisoire());
        detail.setDateDebut(request.getDateDebut());
        return detail;
    }

    public ProjetDetailleResponse toResponse(ProjetDetaille detail) {
        if (detail == null) {
            return null;
        }
        ProjetDetailleResponse.ProjetSummary projet = null;
        if (detail.getProjet() != null) {
            projet = new ProjetDetailleResponse.ProjetSummary(
                    detail.getProjet().getId(), detail.getProjet().getSujet());
        }
        return new ProjetDetailleResponse(detail.getId(), detail.getDescription(),
                detail.getTechnologie(), detail.getCoutProvisoire(), detail.getDateDebut(), projet);
    }
}
