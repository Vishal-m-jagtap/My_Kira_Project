package com.tp.repository;

import com.tp.model.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    @Query("SELECT i.availableStock FROM Inventory i WHERE i.product.id = :productId")
    int findAvailableStockByProductId(int productId);

    int findAvailableStockByProduct_Id(int productId);

//    @Query("SELECT i.availableStock AS availableStock, i.reservedStock AS reservedStock FROM Inventory i WHERE i.product.id = :productId")
//    Optional<Inventory> findByProduct_Id(int productId);

}
