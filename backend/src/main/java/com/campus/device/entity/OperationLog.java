package com.campus.device.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "operation_log")
public class OperationLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String username;

    @Column(length = 20)
    private String action;

    @Column(length = 120)
    private String target;

    @Column(length = 255)
    private String detail;

    private LocalDateTime createdAt = LocalDateTime.now();
}
