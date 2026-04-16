package com.campus.device.repository;

import com.campus.device.entity.DeviceMetric;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface DeviceMetricRepository extends JpaRepository<DeviceMetric, Long> {
    List<DeviceMetric> findTop30ByOrderByCollectedAtDesc();
    List<DeviceMetric> findByCollectedAtBetween(LocalDateTime start, LocalDateTime end);
}
