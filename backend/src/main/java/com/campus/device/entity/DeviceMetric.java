package com.campus.device.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "device_metric")
public class DeviceMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deviceId;

    private Integer loadPercent;

    private Integer temperature;

    private LocalDateTime collectedAt = LocalDateTime.now();
}
