package com.example.irrigation.mapper;

import com.example.irrigation.entity.EnvHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EnvHistoryMapper {
    // 查env_history最新一条数据
    @Select("SELECT * FROM env_history ORDER BY collect_time DESC LIMIT 1")
    EnvHistory getLatestEnvData();
}