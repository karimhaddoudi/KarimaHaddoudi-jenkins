package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetDetailleResponse;
import tn.esprit.backend.mapper.ProjetDetailleMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin("*")
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;
    private final ProjetDetailleMapper projetDetailleMapper;

    @PostMapping("/add")
    public ProjetDetailleResponse addProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        return projetDetailleMapper.toResponse(
                projetDetailleService.addProjetDetaille(projetDetailleMapper.toEntity(request)));
    }

    @PutMapping("/update")
    public ProjetDetailleResponse updateProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        return projetDetailleMapper.toResponse(
                projetDetailleService.updateProjetDetaille(projetDetailleMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleResponse getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleMapper.toResponse(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleResponse> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream()
                .map(projetDetailleMapper::toResponse)
                .toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleResponse> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream()
                .map(projetDetailleMapper::toResponse)
                .toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleResponse assignProjetDetailleToProjet(
            @PathVariable Long projetDetailleId,
            @PathVariable Long projetId) {
        return projetDetailleMapper.toResponse(
                projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}
