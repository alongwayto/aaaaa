package com.campus.device.controller;

import com.campus.device.entity.User;
import com.campus.device.enums.RoleType;
import com.campus.device.exception.BusinessException;
import com.campus.device.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<User> list() {
        return userRepository.findAll();
    }

    @PostMapping
    public User create(@RequestBody Map<String, String> req) {
        String username = req.get("username");
        if (username == null || username.isBlank()) throw new BusinessException("username不能为空");
        if (userRepository.existsByUsername(username)) throw new BusinessException("用户名已存在");
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(req.getOrDefault("password", "User@123")));
        user.setRealName(req.getOrDefault("realName", username));
        user.setEmail(req.get("email"));
        user.setPhone(req.get("phone"));
        user.setRoles(Set.of(RoleType.valueOf(req.getOrDefault("role", "USER"))));
        return userRepository.save(user);
    }

    @PutMapping("/{id}/roles")
    public User roles(@PathVariable Long id, @RequestBody Map<String, String> req) {
        User user = userRepository.findById(id).orElseThrow(() -> new BusinessException("用户不存在"));
        user.setRoles(Set.of(RoleType.valueOf(req.getOrDefault("role", "USER"))));
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "ok";
    }
}
