package com.campus.device.controller;

import com.campus.device.dto.AiRequest;
import com.campus.device.entity.Device;
import com.campus.device.enums.DeviceStatus;
import com.campus.device.repository.DeviceRepository;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final DeviceRepository deviceRepository;

    public AiController(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @PostMapping("/assistant")
    public Map<String, String> assistant(@Validated @RequestBody AiRequest request) {
        List<Device> devices = deviceRepository.findAll();
        long alertCount = devices.stream().filter(d -> d.getStatus() == DeviceStatus.ALERT).count();
        String answer;
        if (request.getQuestion().contains("风险") || request.getQuestion().contains("预警")) {
            answer = "当前告警设备 " + alertCount + " 台，建议优先巡检高频故障设备并安排维护员复核。";
        } else if (request.getQuestion().contains("优化") || request.getQuestion().contains("效率")) {
            answer = "建议按楼栋分组派单，并对离线超过24小时的设备执行批量巡检。";
        } else {
            answer = "AI助手建议：结合设备在线率、故障频次与维护成本做周报分析，持续优化维护策略。";
        }
        Map<String, String> resp = new HashMap<>();
        resp.put("question", request.getQuestion());
        resp.put("answer", answer);
        return resp;
    }
}
