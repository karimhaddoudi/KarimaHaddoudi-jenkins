package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EquipeResponse {
    private final Long id;
    private final String nom;
    private final String specialite;
    private final EntrepriseSummary entreprise;

    @Getter
    @AllArgsConstructor
    public static class EntrepriseSummary {
        private final Long id;
        private final String nom;
    }
}
