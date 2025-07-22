package com.tp.repository;

import com.tp.model.dto.BrandRatingDTO;
import com.tp.model.entities.Category;
import com.tp.model.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Query("SELECT DISTINCT p.brand FROM Product p WHERE LOWER(p.category.name) = LOWER(:name)")
    List<String> getBrandsByCategory(@Param("name") String name);

    @Query("SELECT new com.tp.model.dto.BrandRatingDTO(p.brand, AVG(p.rating)) " +
            "FROM Product p WHERE p.category.id = :categoryId AND p.rating IS NOT NULL " +
            "GROUP BY p.brand " +
            "ORDER BY AVG(p.rating) DESC")
    List<BrandRatingDTO> findBrandsByCategoryOrderByAvgRatingDesc(@Param("categoryId") int categoryId);

    Page<Product> findAllByBrandIgnoreCase(String brand, Pageable pageable);
    Optional<Product> findByNameAndBrand(String productName, String brand);


    Page<Product> findByName(String name, Pageable pageable);

     Optional<Product> getByName(String name);

    void deleteByName(String name);

    Page<Product> findByCategory(Category category, Pageable pageable);




}
