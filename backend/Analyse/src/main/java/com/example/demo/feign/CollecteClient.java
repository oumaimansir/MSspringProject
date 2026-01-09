package com.example.demo.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.DTO.ObservationDTO;

@FeignClient(name = "collecte-service")
public interface CollecteClient {
	
	 @GetMapping("/collecte/observations/{id}")
	  ObservationDTO getObservation(@PathVariable("id") Long id);
	}

