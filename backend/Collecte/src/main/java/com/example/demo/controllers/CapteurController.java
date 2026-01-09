package com.example.demo.controllers;


import com.example.demo.entities.Sensor;
import com.example.demo.repositories.SensorRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/collecte")
public class CapteurController {

  private final SensorRepository capteurRepository;

  public CapteurController(SensorRepository capteurRepository) {
    this.capteurRepository = capteurRepository;
  }

  @GetMapping("/capteurs")
  public List<Sensor> getAll() {
    return capteurRepository.findAll();
  }

  @PostMapping("/capteurs")
  public Sensor create(@RequestBody Sensor capteur) {
    return capteurRepository.save(capteur);
  }

  @GetMapping("/capteurs/{id}")
  public Sensor getById(@PathVariable Long id) {
    return capteurRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Capteur not found"));
  }
}
