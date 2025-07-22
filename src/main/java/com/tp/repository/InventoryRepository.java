package com.tp.repository;

import com.tp.model.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory,Integer> {
    @Query("SELECT i FROM Inventory i WHERE i.reservedStock > 0")
    List<Inventory> findReserveStock();

    Inventory findByProductId(int productId);

    Optional<Inventory> findByProductNameIgnoreCase(String productName);

    @Query("SELECT i.availableStock FROM Inventory i WHERE i.product.id = :productId")
    int findAvailableStockByProduct_Id(int productId);

//    @Query("SELECT i FROM Inventory i WHERE i.product.id = :productId")
//    Optional<Inventory> findByProduct_Id(int productId);


//    @Query("SELECT i.availableStock FROM Inventory i WHERE i.product.id = :productId")
//    Inventory findByProductId(@Param("productId") int productId);

}
