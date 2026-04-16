package com.campus.device.controller;

import com.campus.device.dto.FaultProcessRequest;
import com.campus.device.dto.FaultRequest;
import com.campus.device.entity.Fault;
import com.campus.device.service.FaultService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faults")
public class FaultController {

    private final FaultService faultService;

    public FaultController(FaultService faultService) {
        this.faultService = faultService;
    }

    @GetMapping
    public List<Fault> list() {
        return faultService.list();
    }

    @PostMapping
    public Fault report(@Validated @RequestBody FaultRequest request, Authentication authentication) {
        return faultService.report(request, authentication.getName());
    }

    @PutMapping("/{id}/process")
    @PreAuthorize("hasAnyRole('ADMIN','MAINTAINER')")
    public Fault process(@PathVariable Long id, @Validated @RequestBody FaultProcessRequest request) {
        return faultService.process(id, request);
    }
}
