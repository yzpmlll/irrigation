package com.example.irrigation;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.irrigation.mapper") // 扫描Mapper接口
public class IrrigationApplication {
    public static void main(String[] args) {
        SpringApplication.run(IrrigationApplication.class, args);
    }
}