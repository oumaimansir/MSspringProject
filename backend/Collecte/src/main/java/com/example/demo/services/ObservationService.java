package com.example.demo.services;

import com.example.demo.entities.Observation;
import com.example.demo.repositories.ObservationRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ObservationService {

    private final ObservationRepository repo;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.rabbit.exchange}")
    private String exchange;

    @Value("${app.rabbit.routing-key}")
    private String routingKey;

    public ObservationService(ObservationRepository repo,
                              RabbitTemplate rabbitTemplate,
                              ObjectMapper objectMapper) {
        this.repo = repo;
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public Observation saveAndPublish(Observation obs) {
        obs.setDate(LocalDateTime.now());
        Observation saved = repo.save(obs);
        try {
            String json = objectMapper.writeValueAsString(saved);
            System.out.println("Publishing observation JSON: " + json);
            rabbitTemplate.convertAndSend(exchange, routingKey, json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return saved;
    }
}
