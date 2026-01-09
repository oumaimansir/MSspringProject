package com.example.demo.controllers;

import com.example.demo.DTO.ObservationDTO;
import com.example.demo.entities.Observation;
import com.example.demo.repositories.ObservationRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/collecte/observations")
public class ObservationController {

    private final ObservationRepository repo;

    public ObservationController(ObservationRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/{id}")
    public ObservationDTO getObservation(@PathVariable Long id) {
        Observation obs = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Observation not found"));

        ObservationDTO dto = new ObservationDTO();
        dto.setId(obs.getId());
        dto.setCapteurId(obs.getCapteurId());
        
        dto.setValeur(obs.getValeur());
        dto.setUnite(obs.getUnite());
        dto.setDate(obs.getDate());
        return dto;
    }
    
}
