package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.EquipeResponse;
import tn.esprit.backend.mapper.EquipeMapper;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin("*")
public class EquipeController {

    private final IEquipeService equipeService;
    private final EquipeMapper equipeMapper;

    @PostMapping("/add")
    public EquipeResponse addEquipe(@RequestBody EquipeRequest request) {
        return equipeMapper.toResponse(equipeService.addEquipe(equipeMapper.toEntity(request)));
    }

    @PutMapping("/update")
    public EquipeResponse updateEquipe(@RequestBody EquipeRequest request) {
        return equipeMapper.toResponse(equipeService.updateEquipe(equipeMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeResponse getEquipeById(@PathVariable Long id) {
        return equipeMapper.toResponse(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeResponse> getAllEquipes() {
        return equipeService.getAllEquipes().stream()
                .map(equipeMapper::toResponse)
                .toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeResponse> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream()
                .map(equipeMapper::toResponse)
                .toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeResponse assignEquipeToEntreprise(@PathVariable Long equipeId,
                                                    @PathVariable Long entrepriseId) {
        return equipeMapper.toResponse(
                equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeResponse assignEquipeToProjet(@PathVariable Long equipeId,
                                                @PathVariable Long projetId) {
        return equipeMapper.toResponse(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}
