package com.example.demo.DTO;

import java.time.LocalDateTime;

import lombok.Data;
@Data
public class ObservationDTO {
	private Long id;
	  private Long capteurId;
	  private Double valeur;
	  private String unite;
	  private LocalDateTime date;
}
