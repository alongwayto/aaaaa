package com.campus.device.service;

import com.campus.device.dto.DeviceRequest;
import com.campus.device.entity.Device;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface DeviceService {
    Device create(DeviceRequest request);
    Device update(Long id, DeviceRequest request);
    void delete(Long id);
    List<Device> list();
    void importCsv(MultipartFile file) throws IOException;
    void exportCsv(HttpServletResponse response) throws IOException;
}
