package com.campus.device.controller;

import com.campus.device.entity.OperationLog;
import com.campus.device.repository.OperationLogRepository;
import com.campus.device.service.SystemService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
@PreAuthorize("hasRole('ADMIN')")
public class SystemController {

    private final SystemService systemService;
    private final OperationLogRepository operationLogRepository;

    public SystemController(SystemService systemService, OperationLogRepository operationLogRepository) {
        this.systemService = systemService;
        this.operationLogRepository = operationLogRepository;
    }

    @PostMapping("/backup")
    public Map<String, String> backup() {
        return Map.of("file", systemService.backup());
    }

    @PostMapping("/restore")
    public Map<String, String> restore(@RequestParam String fileName) {
        return Map.of("message", systemService.restore(fileName));
    }

    @GetMapping("/logs")
    public List<OperationLog> logs() {
        return operationLogRepository.findAll();
    }
}
