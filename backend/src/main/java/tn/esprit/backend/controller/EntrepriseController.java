package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EntrepriseResponse;
import tn.esprit.backend.mapper.EntrepriseMapper;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin("*")
public class EntrepriseController {

    private final IEntrepriseService entrepriseService;
    private final EntrepriseMapper entrepriseMapper;

    @PostMapping("/add")
    public EntrepriseResponse addEntreprise(@RequestBody EntrepriseRequest request) {
        return entrepriseMapper.toResponse(
                entrepriseService.addEntreprise(entrepriseMapper.toEntity(request)));
    }

    @PutMapping("/update")
    public EntrepriseResponse updateEntreprise(@RequestBody EntrepriseRequest request) {
        return entrepriseMapper.toResponse(
                entrepriseService.updateEntreprise(entrepriseMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseResponse getEntrepriseById(@PathVariable Long id) {
        return entrepriseMapper.toResponse(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseResponse> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream()
                .map(entrepriseMapper::toResponse)
                .toList();
    }
}
