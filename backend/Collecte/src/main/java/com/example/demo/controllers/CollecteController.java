package com.example.demo.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Observation;
import com.example.demo.repositories.ObservationRepository;
import com.example.demo.services.ObservationService;

@RestController
@RequestMapping("/collecte")
public class CollecteController {

  private final ObservationRepository observationRepository;
  private final ObservationService observationService;

  
  public CollecteController(ObservationRepository observationRepository,
                            ObservationService observationService) {
    this.observationRepository = observationRepository;
    this.observationService = observationService;
  }

  

  @PostMapping("/observations")
  public Observation create(@RequestBody Observation observation) {
    
    return observationService.saveAndPublish(observation);
  }
  @GetMapping("/observations")
  public List<Observation> getAll() {
    return observationRepository.findAll();
  }

}

