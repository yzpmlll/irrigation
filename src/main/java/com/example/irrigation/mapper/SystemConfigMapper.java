package com.example.irrigation.mapper;

import com.example.irrigation.entity.SystemConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface SystemConfigMapper {

    // 获取当前配置
    @Select("SELECT * FROM system_config WHERE id = 1")
    SystemConfig getConfig();

    // 更新配置（自动更新时间）
    @Update("UPDATE system_config SET " +
            "temp_threshold = #{tempThreshold}, " +
            "humidity_threshold = #{humidityThreshold}, " +
            "co2_threshold = #{co2Threshold}, " +
            "soil_moisture_threshold = #{soilMoistureThreshold}, " +
            "update_time = NOW() " +
            "WHERE id = 1")
    int updateConfig(SystemConfig config);
}