package com.example.irrigation.mapper;

import com.example.irrigation.entity.DeviceControl;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface DeviceControlMapper {

    // 获取当前设备状态
    @Select("SELECT * FROM device_control WHERE id = 1")
    DeviceControl getCurrentStatus();

    // 更新设备状态（带时间戳）
    @Update("UPDATE device_control SET mode = #{mode}, light = #{light}, fan = #{fan}, " +
            "humidifier = #{humidifier}, water_pump = #{waterPump}, alarm = #{alarm}, update_time = NOW() " +
            "WHERE id = 1")
    int updateStatus(DeviceControl deviceControl);
}