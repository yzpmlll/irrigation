package com.example.irrigation.entity;

import java.time.LocalDateTime;

public class DeviceControl {
    private Long id;
    private Integer mode;
    private Integer light;
    private Integer fan;
    private Integer humidifier;
    private Integer waterPump;
    private Integer alarm;
    private LocalDateTime updateTime;

    // Getter / Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getMode() { return mode; }
    public void setMode(Integer mode) { this.mode = mode; }

    public Integer getLight() { return light; }
    public void setLight(Integer light) { this.light = light; }

    public Integer getFan() { return fan; }
    public void setFan(Integer fan) { this.fan = fan; }

    public Integer getHumidifier() { return humidifier; }
    public void setHumidifier(Integer humidifier) { this.humidifier = humidifier; }

    public Integer getWaterPump() { return waterPump; }
    public void setWaterPump(Integer waterPump) { this.waterPump = waterPump; }

    public Integer getAlarm() { return alarm; }
    public void setAlarm(Integer alarm) { this.alarm = alarm; }

    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}