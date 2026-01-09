package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Recommandation;
import com.example.demo.services.RecommandationService;

@RestController
@RequestMapping("/analyse")
public class AnalyseController {

  private final RecommandationService recommandationService;

  public AnalyseController(RecommandationService recommandationService) {
    this.recommandationService = recommandationService;
  }

  @PostMapping("/recommandations")
  public Recommandation recommander(@RequestParam Long observationId,
                                    @RequestParam double lat,
                                    @RequestParam double lon) {
    return recommandationService.calculerRecommandation(observationId, lat, lon);
  }

  @GetMapping("/recommandations")
  public List<Recommandation> all() {
    return recommandationService.getAll();
  }
}
