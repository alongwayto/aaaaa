package com.campus.device.dto;

import lombok.Data;

@Data
public class ProfileUpdateRequest {
    private String realName;
    private String email;
    private String phone;
    private String avatar;
}
