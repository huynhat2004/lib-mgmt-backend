package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.config.JwtUtil;
import com.example.libmgmtbackend.entity.User;
import com.example.libmgmtbackend.form.AuthRequest;
import com.example.libmgmtbackend.form.RegisterRequest;
import com.example.libmgmtbackend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @jakarta.annotation.PostConstruct
    public void seedAdmin() {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRole("admin");
            userRepository.save(admin);
        }
    }

    public com.example.libmgmtbackend.dto.AuthResponse login(AuthRequest request) {
        User acc_login = userRepository.findUserByUsername(request.getUsername());
        if (acc_login == null) {
            throw new RuntimeException("User not found");
        }
        if (!passwordEncoder.matches(request.getPassword(), acc_login.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtUtil.generateToken(acc_login.getUsername());
        return new com.example.libmgmtbackend.dto.AuthResponse(token, acc_login.getId(), acc_login.getUsername(), acc_login.getRole());
    }

    public User register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        return userRepository.save(user);
    }
}
