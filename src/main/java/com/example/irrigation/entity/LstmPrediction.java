package com.example.irrigation.entity;

import java.time.LocalDateTime;

public class LstmPrediction {
    private Long id;
    private Integer predictSoilMoisture;
    private Double predictWaterDemand;
    private LocalDateTime predictTime;

    // Getter 和 Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getPredictSoilMoisture() { return predictSoilMoisture; }
    public void setPredictSoilMoisture(Integer predictSoilMoisture) { this.predictSoilMoisture = predictSoilMoisture; }

    public Double getPredictWaterDemand() { return predictWaterDemand; }
    public void setPredictWaterDemand(Double predictWaterDemand) { this.predictWaterDemand = predictWaterDemand; }

    public LocalDateTime getPredictTime() { return predictTime; }
    public void setPredictTime(LocalDateTime predictTime) { this.predictTime = predictTime; }
}