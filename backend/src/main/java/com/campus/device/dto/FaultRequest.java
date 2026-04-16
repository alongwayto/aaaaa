package com.campus.device.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class FaultRequest {
    @NotNull
    private Long deviceId;
    @NotBlank
    private String title;
    private String description;
}
