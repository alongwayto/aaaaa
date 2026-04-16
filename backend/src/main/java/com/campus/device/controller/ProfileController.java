package com.campus.device.controller;

import com.campus.device.dto.ProfileUpdateRequest;
import com.campus.device.entity.User;
import com.campus.device.service.ProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/me")
    public User me(Authentication authentication) {
        return profileService.getByUsername(authentication.getName());
    }

    @PutMapping("/me")
    public User update(Authentication authentication, @Validated @RequestBody ProfileUpdateRequest request) {
        return profileService.update(authentication.getName(), request);
    }
}
