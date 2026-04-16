package com.campus.device.service.impl;

import com.campus.device.entity.Device;
import com.campus.device.entity.Fault;
import com.campus.device.entity.User;
import com.campus.device.exception.BusinessException;
import com.campus.device.repository.DeviceRepository;
import com.campus.device.repository.FaultRepository;
import com.campus.device.repository.UserRepository;
import com.campus.device.service.SystemService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class SystemServiceImpl implements SystemService {

    private final UserRepository userRepository;
    private final DeviceRepository deviceRepository;
    private final FaultRepository faultRepository;
    private final ObjectMapper objectMapper;

    @Value("${app.backup-dir}")
    private String backupDir;

    public SystemServiceImpl(UserRepository userRepository, DeviceRepository deviceRepository, FaultRepository faultRepository, ObjectMapper objectMapper) {
        this.userRepository = userRepository;
        this.deviceRepository = deviceRepository;
        this.faultRepository = faultRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public String backup() {
        try {
            File dir = new File(backupDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String fileName = "backup-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".json";
            File file = new File(dir, fileName);
            BackupPayload payload = new BackupPayload();
            payload.setUsers(userRepository.findAll());
            payload.setDevices(deviceRepository.findAll());
            payload.setFaults(faultRepository.findAll());
            objectMapper.writeValue(file, payload);
            return fileName;
        } catch (IOException e) {
            throw new BusinessException("备份失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public String restore(String fileName) {
        try {
            if (!fileName.matches("^[a-zA-Z0-9._-]+\\.json$")) {
                throw new BusinessException("非法文件名");
            }
            Path basePath = Paths.get(backupDir).toAbsolutePath().normalize();
            Path targetPath = basePath.resolve(fileName).normalize();
            if (!targetPath.startsWith(basePath)) {
                throw new BusinessException("非法访问路径");
            }
            File file = targetPath.toFile();
            if (!file.exists()) {
                throw new BusinessException("备份文件不存在");
            }
            BackupPayload payload = objectMapper.readValue(file, BackupPayload.class);
            faultRepository.deleteAllInBatch();
            deviceRepository.deleteAllInBatch();
            userRepository.deleteAllInBatch();
            userRepository.saveAll(payload.getUsers());
            deviceRepository.saveAll(payload.getDevices());
            faultRepository.saveAll(payload.getFaults());
            return "restore ok";
        } catch (IOException e) {
            throw new BusinessException("恢复失败: " + e.getMessage());
        }
    }

    @Data
    public static class BackupPayload {
        private List<User> users;
        private List<Device> devices;
        private List<Fault> faults;
    }
}
