package com.example.inayath_e_kart.service;

import com.example.inayath_e_kart.dto.LoginRequestDTO;
import com.example.inayath_e_kart.dto.LoginResponseDTO;
import com.example.inayath_e_kart.dto.UserRequestDTO;
import com.example.inayath_e_kart.dto.UserResponseDTO;
import com.example.inayath_e_kart.models.Role;
import com.example.inayath_e_kart.models.User;
import com.example.inayath_e_kart.repositories.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // User registration
    public UserResponseDTO register(UserRequestDTO request) {

        // Check duplicate email
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = new User();

        user.setName(request.name());
        user.setEmail(request.email());

        // Hash password
        user.setPassword(passwordEncoder.encode(request.password()));

        // Assign default role
        user.setRole(Role.CUSTOMER);

        // user.setEnabled(true);

        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public LoginResponseDTO login(@Valid LoginRequestDTO request) {

        return null;
    }
}