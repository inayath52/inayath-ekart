package com.example.inayath_e_kart.dto;

import java.time.Instant;

public record LoginResponseDTO(
        String accessToken,
        String tokenType,
        long expiresIn,
        Instant issuedAt,
        Instant expiresAt
) {}
