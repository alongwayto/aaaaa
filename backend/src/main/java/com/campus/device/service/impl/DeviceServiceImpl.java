package com.campus.device.service.impl;

import com.campus.device.dto.DeviceRequest;
import com.campus.device.entity.Device;
import com.campus.device.exception.BusinessException;
import com.campus.device.repository.DeviceRepository;
import com.campus.device.service.DeviceService;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    @Transactional
    public Device create(DeviceRequest request) {
        if (deviceRepository.findByCode(request.getCode()).isPresent()) {
            throw new BusinessException("设备编码已存在");
        }
        Device device = new Device();
        copy(device, request);
        return deviceRepository.save(device);
    }

    @Override
    @Transactional
    public Device update(Long id, DeviceRequest request) {
        Device device = deviceRepository.findById(id).orElseThrow(() -> new BusinessException("设备不存在"));
        copy(device, request);
        return deviceRepository.save(device);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        deviceRepository.deleteById(id);
    }

    @Override
    public List<Device> list() {
        return deviceRepository.findAll();
    }

    @Override
    @Transactional
    public void importCsv(MultipartFile file) throws IOException {
        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            try {
                String[] row;
                reader.readNext();
                while ((row = reader.readNext()) != null) {
                    DeviceRequest request = new DeviceRequest();
                    request.setCode(row[0]);
                    request.setName(row[1]);
                    request.setCategory(row[2]);
                    request.setTag(row[3]);
                    request.setLocation(row[4]);
                    request.setRuntimeParams(row.length > 5 ? row[5] : null);
                    deviceRepository.findByCode(request.getCode()).ifPresentOrElse(d -> {
                        copy(d, request);
                        deviceRepository.save(d);
                    }, () -> {
                        Device d = new Device();
                        copy(d, request);
                        deviceRepository.save(d);
                    });
                }
            } catch (CsvValidationException e) {
                throw new IOException(e);
            }
        }
    }

    @Override
    public void exportCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=devices.csv");
        try (CSVWriter writer = new CSVWriter(response.getWriter())) {
            writer.writeNext(new String[]{"code", "name", "category", "tag", "location", "runtimeParams"});
            for (Device d : deviceRepository.findAll()) {
                writer.writeNext(new String[]{d.getCode(), d.getName(), d.getCategory(), d.getTag(), d.getLocation(), d.getRuntimeParams()});
            }
        }
    }

    private static void copy(Device device, DeviceRequest request) {
        device.setCode(request.getCode());
        device.setName(request.getName());
        device.setCategory(request.getCategory());
        device.setTag(request.getTag());
        device.setLocation(request.getLocation());
        if (request.getStatus() != null) {
            device.setStatus(request.getStatus());
        }
        device.setRuntimeParams(request.getRuntimeParams());
    }
}
