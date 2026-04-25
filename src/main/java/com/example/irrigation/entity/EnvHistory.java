package com.example.irrigation.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data // 自动生成getter/setter，需要Lombok的话IDEA要装插件，不装也可以手动写
public class EnvHistory {
    private Long id;
    private Double temperature;
    private Integer humidity;
    private Integer soilMoisture;
    private Integer co2;
    private Integer lightIntensity;
    private Double windSpeed;
    private LocalDateTime collectTime;
}