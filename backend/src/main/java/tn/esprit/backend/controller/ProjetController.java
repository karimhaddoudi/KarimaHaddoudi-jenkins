package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.dto.ProjetResponse;
import tn.esprit.backend.mapper.ProjetMapper;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin("*")
public class ProjetController {

    private final IProjetService projetService;
    private final ProjetMapper projetMapper;

    @PostMapping("/add")
    public ProjetResponse addProjet(@RequestBody ProjetRequest request) {
        return projetMapper.toResponse(projetService.addProjet(projetMapper.toEntity(request)));
    }

    @PutMapping("/update")
    public ProjetResponse updateProjet(@RequestBody ProjetRequest request) {
        return projetMapper.toResponse(projetService.updateProjet(projetMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetResponse getProjetById(@PathVariable Long id) {
        return projetMapper.toResponse(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetResponse> getAllProjets() {
        return projetService.getAllProjets().stream()
                .map(projetMapper::toResponse)
                .toList();
    }
}
