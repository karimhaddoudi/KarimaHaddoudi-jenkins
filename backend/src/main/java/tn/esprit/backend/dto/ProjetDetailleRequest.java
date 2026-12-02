package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDetailleRequest {
    private Long id;
    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;
    private ProjetReference projet;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjetReference {
        private Long id;
    }
}
