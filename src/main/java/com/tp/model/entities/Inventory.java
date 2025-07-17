package com.tp.model.entities;

import com.tp.model.baseEntities.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inventory extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne
    @JoinColumn(name = "product_id", unique = true)
    @ToString.Exclude
    private Product product;

    private int availableStock;
    private int reservedStock;
}
