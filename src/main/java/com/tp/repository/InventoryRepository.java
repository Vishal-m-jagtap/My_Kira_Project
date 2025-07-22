package com.tp.repository;

import com.tp.model.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory,Integer> {
    Optional<Inventory> findByProductNameIgnoreCase(String productName);
}

