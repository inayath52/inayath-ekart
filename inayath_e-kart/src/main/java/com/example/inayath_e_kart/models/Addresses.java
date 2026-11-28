package com.example.inayath_e_kart.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table
public class Addresses {

    public Addresses() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name= "user_id", nullable = false)
    private User user;

    @Column(name = "address_line", nullable = false)
    private String addressLine;

    private String city;

    @Column(name = "postal_code", nullable = false)
    private String postalCode;

    private String country;

    private String phone;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
