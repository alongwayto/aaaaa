package com.campus.device.service;

import com.campus.device.dto.FaultProcessRequest;
import com.campus.device.dto.FaultRequest;
import com.campus.device.entity.Fault;

import java.util.List;

public interface FaultService {
    Fault report(FaultRequest request, String username);
    Fault process(Long id, FaultProcessRequest request);
    List<Fault> list();
}
