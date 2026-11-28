package com.example.inayath_e_kart.dto;
import com.example.inayath_e_kart.models.Role;
public record UserResponseDTO(
        int id,
        String name,
        String email,
        Role role
) {

}
