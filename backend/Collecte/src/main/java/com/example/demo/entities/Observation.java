package com.example.demo.entities;
import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "observations")
@Data
public class Observation implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long capteurId;
    private double valeur;
    private String unite;

    private LocalDateTime date; 
}
