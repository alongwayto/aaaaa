package com.campus.device.controller;

import com.campus.device.entity.Device;
import com.campus.device.entity.Fault;
import com.campus.device.enums.DeviceStatus;
import com.campus.device.repository.DeviceRepository;
import com.campus.device.repository.FaultRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final DeviceRepository deviceRepository;
    private final FaultRepository faultRepository;

    public AnalyticsController(DeviceRepository deviceRepository, FaultRepository faultRepository) {
        this.deviceRepository = deviceRepository;
        this.faultRepository = faultRepository;
    }

    @GetMapping("/usage-rate")
    public Map<String, Object> usageRate() {
        List<Device> devices = deviceRepository.findAll();
        long online = devices.stream().filter(d -> d.getStatus() == DeviceStatus.ONLINE).count();
        double rate = devices.isEmpty() ? 0 : (double) online / devices.size();
        Map<String, Object> resp = new HashMap<>();
        resp.put("usageRate", rate);
        return resp;
    }

    @GetMapping("/maintenance-cost")
    public Map<String, Object> maintenanceCost() {
        BigDecimal total = faultRepository.findAll().stream()
                .map(Fault::getMaintenanceCost)
                .filter(c -> c != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Object> resp = new HashMap<>();
        resp.put("totalCost", total);
        return resp;
    }

    @GetMapping("/fault-frequency")
    public Map<String, Long> faultFrequency() {
        return faultRepository.findAll().stream()
                .collect(Collectors.groupingBy(Fault::getTitle, Collectors.counting()));
    }
}
