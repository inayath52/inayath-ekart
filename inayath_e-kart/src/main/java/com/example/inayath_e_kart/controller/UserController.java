package com.example.inayath_e_kart.controller;

import com.example.inayath_e_kart.dto.UserResponseDTO;
import com.example.inayath_e_kart.dto.UserUpdateDTO;
import com.example.inayath_e_kart.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get current user
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(
                userService.getProfile(userDetails.getUsername())
        );
    }

    // Update profile
    @PutMapping("/me")
    public ResponseEntity<UserResponseDTO> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UserUpdateDTO request) {

        return ResponseEntity.ok(
                userService.updateProfile(userDetails.getUsername(), request)
        );
    }
}