package com.tp.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tp.model.baseEntities.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JoinColumn(name = "category_id")
    private Category category;

    private String description;
    private int quantity;
    private double price;
    private String brand;
    private double discount;
    private int maxPurchaseQuantity;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] image;

    private Double rating;

    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL)
    @ToString.Exclude
    private Inventory inventory;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Review> reviews;
    @ToString.Exclude
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<CartItem> cartItems;
}
