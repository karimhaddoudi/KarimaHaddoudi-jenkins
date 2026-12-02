package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EntrepriseResponse {
    private final Long id;
    private final String nom;
    private final String adresse;
}
