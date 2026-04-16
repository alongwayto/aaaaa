package com.campus.device.controller;

import com.campus.device.dto.DeviceRequest;
import com.campus.device.entity.Device;
import com.campus.device.service.DeviceService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public List<Device> list() {
        return deviceService.list();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MAINTAINER')")
    public Device create(@Validated @RequestBody DeviceRequest request) {
        return deviceService.create(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MAINTAINER')")
    public Device update(@PathVariable Long id, @Validated @RequestBody DeviceRequest request) {
        return deviceService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        deviceService.delete(id);
        return "ok";
    }

    @PostMapping("/import")
    @PreAuthorize("hasAnyRole('ADMIN','MAINTAINER')")
    public String importCsv(@RequestParam("file") MultipartFile file) throws IOException {
        deviceService.importCsv(file);
        return "ok";
    }

    @GetMapping("/export")
    @PreAuthorize("hasAnyRole('ADMIN','MAINTAINER')")
    public void exportCsv(HttpServletResponse response) throws IOException {
        deviceService.exportCsv(response);
    }
}
