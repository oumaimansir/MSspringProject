package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.ObservationDTO;
import com.example.demo.DTO.WeatherResponse;
import com.example.demo.entities.Recommandation;
import com.example.demo.feign.CollecteClient;
import com.example.demo.repositories.RecommandationRepository;

@Service
public class RecommandationService {

  private final CollecteClient collecteClient;
  private final WeatherService weatherService;
  private final RecommandationRepository recommandationRepository;

  public RecommandationService(CollecteClient collecteClient,
                               WeatherService weatherService,
                               RecommandationRepository recommandationRepository) {
    this.collecteClient = collecteClient;
    this.weatherService = weatherService;
    this.recommandationRepository = recommandationRepository;
  }

  public Recommandation calculerRecommandation(Long observationId, double lat, double lon) {

	    ObservationDTO observation = collecteClient.getObservation(observationId);
	    double humiditeSol = observation.getValeur(); // si cette obs représente l’humidité du sol

	    WeatherResponse weather = weatherService.getWeatherByLatLon(lat, lon).block();
	    double pluiePrevue = 0.0;
	    double temperature = weather.getMain().getTemp();

	    double quantiteEau = ruleBasedIrrigation(humiditeSol, temperature, pluiePrevue);

	    String justification = String.format(
	      "Observation %d : humidité %.1f%%, température %.1f°C, pluie prévue %.1f mm",
	      observationId, humiditeSol, temperature, pluiePrevue
	    );

	    Recommandation rec = new Recommandation();
	    rec.setParcelleId(null); 
	    rec.setQuantiteEau(quantiteEau);
	    rec.setJustification(justification);
	    rec.setDateCalcul(LocalDateTime.now());

	    return recommandationRepository.save(rec);
	  }

	  public List<Recommandation> getAll() {
	    return recommandationRepository.findAll();
	  }

	  private double ruleBasedIrrigation(double humiditeSol, double temperature, double pluiePrevue) {
	    double base = 20.0;
	    if (humiditeSol < 30) base += 20;
	    if (temperature > 30) base += 10;
	    if (pluiePrevue > 5) base -= 15;
	    return Math.max(base, 0.0);
	  }

	public void updateModelPerformanceWithNewObservation(ObservationDTO obs) {
		System.out.println("Model updated with observation id=" + obs.getId());
	  }
}
