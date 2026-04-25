package com.example.irrigation.Controller;

import com.example.irrigation.entity.DeviceControl;
import com.example.irrigation.mapper.DeviceControlMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/device")
@CrossOrigin(origins = "*")
public class DeviceController {

    private final DeviceControlMapper deviceControlMapper;

    public DeviceController(DeviceControlMapper deviceControlMapper) {
        this.deviceControlMapper = deviceControlMapper;
    }

    // 获取当前设备状态（给前端初始化用）
    @GetMapping("/status")
    public DeviceControl getStatus() {
        return deviceControlMapper.getCurrentStatus();
    }

    // 更新设备状态（前端开关点击时调用）
    @PostMapping("/update")
    public String updateStatus(@RequestBody DeviceControl deviceControl) {
        deviceControlMapper.updateStatus(deviceControl);
        return "success";
    }
}