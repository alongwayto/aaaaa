package com.campus.device.controller;

import com.campus.device.entity.Device;
import com.campus.device.entity.DeviceMetric;
import com.campus.device.enums.DeviceStatus;
import com.campus.device.repository.DeviceMetricRepository;
import com.campus.device.repository.DeviceRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/monitor")
public class MonitoringController {

    private final DeviceRepository deviceRepository;
    private final DeviceMetricRepository deviceMetricRepository;

    public MonitoringController(DeviceRepository deviceRepository, DeviceMetricRepository deviceMetricRepository) {
        this.deviceRepository = deviceRepository;
        this.deviceMetricRepository = deviceMetricRepository;
    }

    @GetMapping("/overview")
    public Map<String, Object> overview() {
        List<Device> devices = deviceRepository.findAll();
        long online = devices.stream().filter(d -> d.getStatus() == DeviceStatus.ONLINE).count();
        long alert = devices.stream().filter(d -> d.getStatus() == DeviceStatus.ALERT).count();
        Map<String, Object> m = new HashMap<>();
        m.put("total", devices.size());
        m.put("online", online);
        m.put("alert", alert);
        m.put("offline", devices.size() - online);
        return m;
    }

    @GetMapping("/trend")
    public List<DeviceMetric> trend() {
        LocalDateTime start = LocalDateTime.now().minusDays(7);
        return deviceMetricRepository.findByCollectedAtBetween(start, LocalDateTime.now());
    }
}
