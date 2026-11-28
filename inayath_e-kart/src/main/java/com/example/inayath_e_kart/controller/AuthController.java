package com.example.inayath_e_kart.controller;

import com.example.inayath_e_kart.dto.LoginRequestDTO;
import com.example.inayath_e_kart.dto.LoginResponseDTO;
import com.example.inayath_e_kart.dto.UserRequestDTO;
import com.example.inayath_e_kart.dto.UserResponseDTO;
import com.example.inayath_e_kart.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(
            @Valid @RequestBody UserRequestDTO request) {

        UserResponseDTO user = authService.register(request);

        return ResponseEntity.status(201).body(user);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request) {

        LoginResponseDTO response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}