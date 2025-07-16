package com.tp.model.baseEntities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@ToString
public abstract class OrderBaseEntity {

    @Column(name = "purchase_date", updatable = false)
    private LocalDateTime purchaseDate;

    @Column(name = "delivered_date")
    private LocalDateTime deliveredDate;

    @PrePersist
    protected void onOrderCreate() {
        this.purchaseDate = LocalDateTime.now(); // set when order is placed
    }

    // deliveredDate will be set manually when order is delivered
}
