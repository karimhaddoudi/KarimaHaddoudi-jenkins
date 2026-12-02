package tn.esprit.backend.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.dto.ProjetResponse;
import tn.esprit.backend.entity.Projet;

@Component
public class ProjetMapper {

    public Projet toEntity(ProjetRequest request) {
        Projet projet = new Projet();
        projet.setId(request.getId());
        projet.setSujet(request.getSujet());
        return projet;
    }

    public ProjetResponse toResponse(Projet projet) {
        if (projet == null) {
            return null;
        }
        return new ProjetResponse(projet.getId(), projet.getSujet());
    }
}
