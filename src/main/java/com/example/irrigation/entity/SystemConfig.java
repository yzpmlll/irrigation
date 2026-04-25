package com.example.irrigation.entity;

import java.time.LocalDateTime;

public class SystemConfig {
    private Long id;
    private Integer tempThreshold;
    private Integer humidityThreshold;
    private Integer co2Threshold;
    private Integer soilMoistureThreshold;
    private LocalDateTime updateTime;

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getTempThreshold() { return tempThreshold; }
    public void setTempThreshold(Integer tempThreshold) { this.tempThreshold = tempThreshold; }

    public Integer getHumidityThreshold() { return humidityThreshold; }
    public void setHumidityThreshold(Integer humidityThreshold) { this.humidityThreshold = humidityThreshold; }

    public Integer getCo2Threshold() { return co2Threshold; }
    public void setCo2Threshold(Integer co2Threshold) { this.co2Threshold = co2Threshold; }

    public Integer getSoilMoistureThreshold() { return soilMoistureThreshold; }
    public void setSoilMoistureThreshold(Integer soilMoistureThreshold) { this.soilMoistureThreshold = soilMoistureThreshold; }

    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}