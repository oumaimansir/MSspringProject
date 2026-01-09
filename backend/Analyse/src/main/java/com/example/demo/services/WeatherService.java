package com.example.demo.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.DTO.WeatherResponse;

import reactor.core.publisher.Mono;
@Service
public class WeatherService {

  private final WebClient webClient;

  @Value("${weather.api.key}")
  private String apiKey;

  public WeatherService(@Value("${weather.api.base-url}") String baseUrl) {
    this.webClient = WebClient.builder()
        .baseUrl(baseUrl)
        .build();
  }

  public Mono<WeatherResponse> getWeatherByLatLon(double lat, double lon) {
    return webClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/weather")
            .queryParam("lat", lat)
            .queryParam("lon", lon)
            .queryParam("appid", apiKey)
            .queryParam("units", "metric")
            .build())
        .retrieve()
        .bodyToMono(WeatherResponse.class);
  }
}