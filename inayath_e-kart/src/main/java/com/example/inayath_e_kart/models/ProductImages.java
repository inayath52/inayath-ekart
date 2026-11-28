package com.example.inayath_e_kart.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "product_images")
public class ProductImages {

    public ProductImages() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products productId;

    @Column(name = "image_url", nullable = false)
    private String imageURL;

    @Column(name = "is_primary", nullable = false)
    private boolean primary;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
