package com.campus.device.controller;

import com.campus.device.dto.AuthRequest;
import com.campus.device.dto.AuthResponse;
import com.campus.device.dto.RegisterRequest;
import com.campus.device.service.AuthService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@Validated @RequestBody AuthRequest request) {
        return authService.login(request);
    }

    @PostMapping("/register")
    public String register(@Validated @RequestBody RegisterRequest request) {
        authService.register(request);
        return "ok";
    }
}
