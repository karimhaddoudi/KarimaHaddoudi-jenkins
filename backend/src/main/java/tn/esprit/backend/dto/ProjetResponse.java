package tn.esprit.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProjetResponse {
    private final Long id;
    private final String sujet;
}
