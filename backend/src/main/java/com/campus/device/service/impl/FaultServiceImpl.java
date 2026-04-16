package com.campus.device.service.impl;

import com.campus.device.dto.FaultProcessRequest;
import com.campus.device.dto.FaultRequest;
import com.campus.device.entity.Fault;
import com.campus.device.entity.User;
import com.campus.device.exception.BusinessException;
import com.campus.device.repository.FaultRepository;
import com.campus.device.repository.UserRepository;
import com.campus.device.service.FaultService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FaultServiceImpl implements FaultService {

    private final FaultRepository faultRepository;
    private final UserRepository userRepository;

    public FaultServiceImpl(FaultRepository faultRepository, UserRepository userRepository) {
        this.faultRepository = faultRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Fault report(FaultRequest request, String username) {
        User reporter = userRepository.findByUsername(username).orElseThrow(() -> new BusinessException("用户不存在"));
        Fault fault = new Fault();
        fault.setDeviceId(request.getDeviceId());
        fault.setTitle(request.getTitle());
        fault.setDescription(request.getDescription());
        fault.setReporterId(reporter.getId());
        return faultRepository.save(fault);
    }

    @Override
    @Transactional
    public Fault process(Long id, FaultProcessRequest request) {
        Fault fault = faultRepository.findById(id).orElseThrow(() -> new BusinessException("故障不存在"));
        fault.setStatus(request.getStatus());
        fault.setAssigneeId(request.getAssigneeId());
        fault.setMaintenanceCost(request.getMaintenanceCost());
        fault.setResult(request.getResult());
        fault.setUpdatedAt(LocalDateTime.now());
        return faultRepository.save(fault);
    }

    @Override
    public List<Fault> list() {
        return faultRepository.findAll();
    }
}
