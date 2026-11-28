package com.example.inayath_e_kart.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table
public class OrderItems {

    public OrderItems() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Orders orderId;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products productId;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private int price;

}
