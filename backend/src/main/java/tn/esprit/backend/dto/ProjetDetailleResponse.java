package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ProjetDetailleResponse {
    private final Long id;
    private final String description;
    private final String technologie;
    private final Double coutProvisoire;
    private final LocalDate dateDebut;
    private final ProjetSummary projet;

    @Getter
    @AllArgsConstructor
    public static class ProjetSummary {
        private final Long id;
        private final String sujet;
    }
}
