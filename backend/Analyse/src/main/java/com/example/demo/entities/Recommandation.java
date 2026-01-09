package com.example.demo.entities;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "recommandations")
@Data
public class Recommandation {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long parcelleId;
    private double quantiteEau;

    @Column(length = 1000)
    private String justification;

    private LocalDateTime dateCalcul;
}
