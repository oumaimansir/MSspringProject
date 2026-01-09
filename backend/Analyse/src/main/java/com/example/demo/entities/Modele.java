package com.example.demo.entities;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "models")
@Data
public class Modele {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; 
    private String version;
    private LocalDateTime  dateApprentissage;
    @Column(name = "precision_value")
    private Double precisionValue;
}
