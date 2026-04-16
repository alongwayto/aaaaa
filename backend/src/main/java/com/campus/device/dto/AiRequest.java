package com.campus.device.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AiRequest {
    @NotBlank
    private String question;
}
