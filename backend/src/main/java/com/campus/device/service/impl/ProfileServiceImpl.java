package com.campus.device.service.impl;

import com.campus.device.dto.ProfileUpdateRequest;
import com.campus.device.entity.User;
import com.campus.device.exception.BusinessException;
import com.campus.device.repository.UserRepository;
import com.campus.device.service.ProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;

    public ProfileServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new BusinessException("用户不存在"));
    }

    @Override
    @Transactional
    public User update(String username, ProfileUpdateRequest request) {
        User user = getByUsername(username);
        if (request.getRealName() != null) user.setRealName(request.getRealName());
        if (request.getEmail() != null) user.setEmail(request.getEmail());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAvatar() != null) user.setAvatar(request.getAvatar());
        return userRepository.save(user);
    }
}
