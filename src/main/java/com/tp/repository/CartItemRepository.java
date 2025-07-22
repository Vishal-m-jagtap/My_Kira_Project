package com.tp.repository;

import com.tp.model.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Integer> {
    void deleteByCartIdAndProductId(int id, int productId);
}
