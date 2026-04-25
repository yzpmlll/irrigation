package com.example.irrigation.Controller;

import com.example.irrigation.entity.SystemConfig;
import com.example.irrigation.mapper.SystemConfigMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/config")
@CrossOrigin(origins = "*")
public class SystemConfigController {

    private final SystemConfigMapper configMapper;

    public SystemConfigController(SystemConfigMapper configMapper) {
        this.configMapper = configMapper;
    }

    // 获取当前阈值配置
    @GetMapping("/get")
    public SystemConfig getConfig() {
        return configMapper.getConfig();
    }

    // 更新阈值配置
    @PostMapping("/update")
    public String updateConfig(@RequestBody SystemConfig config) {
        configMapper.updateConfig(config);
        return "success";
    }
}