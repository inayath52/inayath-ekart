package com.example.inayath_e_kart.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(
        name = "cart_items",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"cartid", "productId"}
                )
        }
)
public class CartItems {

    public CartItems() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "cart_items", nullable = false)
    private Carts cartId;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products productId;

    @Column(nullable = false)
    private int quantity;

}
