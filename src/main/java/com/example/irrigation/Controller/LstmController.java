package com.example.irrigation.Controller;

import com.example.irrigation.entity.LstmPrediction;
import com.example.irrigation.mapper.LstmMapper;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lstm")
@CrossOrigin(origins = "*")
public class LstmController {

    private final LstmMapper lstmMapper;

    // 构造注入 Mapper
    public LstmController(LstmMapper lstmMapper) {
        this.lstmMapper = lstmMapper;
    }

    @GetMapping("/latest")
    public LstmPrediction getLatest() {
        return lstmMapper.getLatestPrediction();
    }
}