package com.campus.device.repository;

import com.campus.device.entity.Fault;
import com.campus.device.enums.FaultStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FaultRepository extends JpaRepository<Fault, Long> {
    long countByStatus(FaultStatus status);
    List<Fault> findByStatus(FaultStatus status);
}
