package com.tp.repository;

import com.tp.model.entities.Category;
import com.tp.model.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    Optional<Product> findByNameAndBrand(String productName, String brand);


    Page<Product> findByName(String name, Pageable pageable);

    Optional<Product> findByName(String name);

    void deleteByName(String name);

    Page<Product> findByCategory(Category category, Pageable pageable);

}
