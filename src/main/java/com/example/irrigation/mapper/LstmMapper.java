package com.example.irrigation.mapper;

import com.example.irrigation.entity.LstmPrediction;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LstmMapper {
    @Select("SELECT predict_soil_moisture, predict_water_demand, predict_time " +
            "FROM lstm_prediction " +
            "ORDER BY id DESC LIMIT 1")
    LstmPrediction getLatestPrediction();
}