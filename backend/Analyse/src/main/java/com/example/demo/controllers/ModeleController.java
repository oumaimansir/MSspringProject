package com.example.demo.controllers;

import com.example.demo.entities.Modele;
import com.example.demo.repositories.ModelRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/analyse")

public class ModeleController {

  private final ModelRepository modeleRepo;

  public ModeleController(ModelRepository modeleRepo) {
    this.modeleRepo = modeleRepo;
  }

  @GetMapping("/modeles")
  public List<Modele> getAll() {
    return modeleRepo.findAll();
  }

  @PostMapping("/modeles")
  public Modele create(@RequestBody Modele m) {
    if (m.getDateApprentissage() == null) {
      m.setDateApprentissage(LocalDateTime.now());
    }
    return modeleRepo.save(m);
  }

  @GetMapping("/modeles/{id}")
  public Modele getById(@PathVariable Long id) {
    return modeleRepo.findById(id)
      .orElseThrow(() -> new RuntimeException("Modele not found"));
  }
}
