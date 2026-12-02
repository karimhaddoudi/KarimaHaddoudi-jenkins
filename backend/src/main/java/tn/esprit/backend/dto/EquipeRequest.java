package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipeRequest {
    private Long id;
    private String nom;
    private String specialite;
    private EntrepriseReference entreprise;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EntrepriseReference {
        private Long id;
    }
}
