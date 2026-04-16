package com.campus.device.dto;

import com.campus.device.enums.DeviceStatus;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class DeviceRequest {
    @NotBlank
    private String code;
    @NotBlank
    private String name;
    private String category;
    private String tag;
    private String location;
    private DeviceStatus status;
    private String runtimeParams;
}
