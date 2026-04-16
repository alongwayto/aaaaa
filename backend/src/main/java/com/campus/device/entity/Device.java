package com.campus.device.entity;

import com.campus.device.enums.DeviceStatus;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "device")
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String category;

    @Column(length = 50)
    private String tag;

    @Column(length = 100)
    private String location;

    @Enumerated(EnumType.STRING)
    private DeviceStatus status = DeviceStatus.OFFLINE;

    @Column(length = 255)
    private String runtimeParams;

    private LocalDateTime lastSeen;

    private LocalDateTime createdAt = LocalDateTime.now();
}
