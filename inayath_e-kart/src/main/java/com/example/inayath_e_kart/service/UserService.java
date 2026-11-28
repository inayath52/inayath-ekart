package com.example.inayath_e_kart.service;

import com.example.inayath_e_kart.dto.UserResponseDTO;
import com.example.inayath_e_kart.dto.UserUpdateDTO;
import com.example.inayath_e_kart.models.User;
import com.example.inayath_e_kart.repositories.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get user profile
    public UserResponseDTO getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return convertToDTO(user);
    }

    // Update user profile
    public UserResponseDTO updateProfile(String email, UserUpdateDTO dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check whether another user already uses this email
        userRepository.findByEmail(dto.email())
                .filter(existingUser -> existingUser.getId() != user.getId())
                .ifPresent(existingUser -> {
                    throw new IllegalArgumentException("Email already registered");
                });

        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userRepository.save(user);

        return convertToDTO(updatedUser);
    }

    // Convert Entity to DTO
    private UserResponseDTO convertToDTO(User user) {

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
