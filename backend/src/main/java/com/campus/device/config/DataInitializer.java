package com.campus.device.config;

import com.campus.device.entity.Device;
import com.campus.device.entity.User;
import com.campus.device.enums.DeviceStatus;
import com.campus.device.enums.RoleType;
import com.campus.device.repository.DeviceRepository;
import com.campus.device.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository, DeviceRepository deviceRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setRealName("系统管理员");
                admin.getRoles().add(RoleType.ADMIN);
                userRepository.save(admin);
            }
            if (!userRepository.existsByUsername("maintainer")) {
                User maintainer = new User();
                maintainer.setUsername("maintainer");
                maintainer.setPassword(passwordEncoder.encode("Maintainer@123"));
                maintainer.setRealName("维护员");
                maintainer.getRoles().add(RoleType.MAINTAINER);
                userRepository.save(maintainer);
            }
            if (deviceRepository.count() == 0) {
                Device d = new Device();
                d.setCode("DEV-1001");
                d.setName("图书馆温湿度传感器");
                d.setCategory("环境监测");
                d.setTag("传感器");
                d.setLocation("图书馆一层");
                d.setStatus(DeviceStatus.ONLINE);
                d.setRuntimeParams("temp=24,hum=45");
                deviceRepository.save(d);
            }
        };
    }
}
