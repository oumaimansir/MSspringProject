package com.example.demo.services;

import com.example.demo.DTO.ObservationDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ObservationConsumer {

    private final ObjectMapper objectMapper;
    private final RecommandationService recommandationService;

    public ObservationConsumer(ObjectMapper objectMapper,
                               RecommandationService recommandationService) {
        this.objectMapper = objectMapper;
        this.recommandationService = recommandationService;
    }

    @RabbitListener(queues = "${app.rabbit.queue}")
    public void onObservationReceived(String messageJson) {
        try {
        	System.out.println("Received message JSON: " + messageJson);
            ObservationDTO obs = objectMapper.readValue(messageJson, ObservationDTO.class);
            recommandationService.updateModelPerformanceWithNewObservation(obs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
