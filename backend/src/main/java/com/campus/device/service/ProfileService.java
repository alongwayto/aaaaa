package com.campus.device.service;

import com.campus.device.dto.ProfileUpdateRequest;
import com.campus.device.entity.User;

public interface ProfileService {
    User getByUsername(String username);
    User update(String username, ProfileUpdateRequest request);
}
