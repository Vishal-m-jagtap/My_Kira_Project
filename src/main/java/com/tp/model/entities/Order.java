package com.tp.model.entities;

import com.tp.model.baseEntities.BaseEntity;
import com.tp.model.baseEntities.OrderBaseEntity;
import com.tp.model.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;

@Entity
@Table(name = "orders") // 'order' is a reserved word
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order extends OrderBaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private double totalAmount;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

}
