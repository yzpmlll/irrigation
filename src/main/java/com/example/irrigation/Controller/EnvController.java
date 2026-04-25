package com.example.irrigation.Controller;

import com.example.irrigation.entity.EnvHistory;
import com.example.irrigation.mapper.EnvHistoryMapper;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/env")
@CrossOrigin(origins = "*") // 解决跨域问题，让Vue3能正常调用
public class EnvController {

    private final EnvHistoryMapper envHistoryMapper;

    // 构造注入Mapper
    public EnvController(EnvHistoryMapper envHistoryMapper) {
        this.envHistoryMapper = envHistoryMapper;
    }

    // 提供获取最新环境数据的接口
    @GetMapping("/latest")
    public EnvHistory getLatestData() {
        return envHistoryMapper.getLatestEnvData();
    }
}