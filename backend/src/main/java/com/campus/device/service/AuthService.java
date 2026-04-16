package com.campus.device.service;

import com.campus.device.dto.AuthRequest;
import com.campus.device.dto.AuthResponse;
import com.campus.device.dto.RegisterRequest;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    void register(RegisterRequest request);
}
