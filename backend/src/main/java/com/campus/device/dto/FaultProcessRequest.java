package com.campus.device.dto;

import com.campus.device.enums.FaultStatus;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class FaultProcessRequest {
    private Long assigneeId;
    @NotNull
    private FaultStatus status;
    private BigDecimal maintenanceCost;
    private String result;
}
