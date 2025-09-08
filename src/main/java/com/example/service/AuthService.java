package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.dto.UserResponse;
import com.example.exception.NotFoundException;
import com.example.model.User;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // Register user
    public UserResponse register(RegisterRequest req) {
        userRepo.findByEmail(req.getEmail()).ifPresent(u -> {
            throw new IllegalArgumentException("Email already registered");
        });

        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setPassword(req.getPassword()); // 🔴 storing plain password (NOT recommended)
        u.setRole(req.getRole());

        User saved = userRepo.save(u);

        return new UserResponse(saved.getId(),
                                saved.getName(),
                                saved.getEmail(),
                                saved.getRole());
    }

    // Login user
    public UserResponse login(LoginRequest req) {
        User u = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!req.getPassword().equals(u.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        return new UserResponse(u.getId(),
                                u.getName(),
                                u.getEmail(),
                                u.getRole());
    }
}
