package com.example.demo.DTO;

import java.time.LocalDateTime;

public class ObservationDTO {

    private Long id;
    private Long parcelleId;
    private Long capteurId;
    private double valeur;
    private String unite;
    private LocalDateTime date;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getParcelleId() { return parcelleId; }
    public void setParcelleId(Long parcelleId) { this.parcelleId = parcelleId; }

    public Long getCapteurId() { return capteurId; }
    public void setCapteurId(Long capteurId) { this.capteurId = capteurId; }

    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }

    public String getUnite() { return unite; }
    public void setUnite(String unite) { this.unite = unite; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
