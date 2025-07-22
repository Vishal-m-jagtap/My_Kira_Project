package com.tp.repository;

import com.tp.model.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findCategoryByName(String name);
    @Query("SELECT c FROM Category c WHERE LOWER(c.name) = LOWER(:name)")
    Category findByNameIgnoreCase(@Param("name") String name);
//    Optional<Category> findByName(String name);

//    Page<Category> findByCategoryName(String name, Pageable pageable);

    Category findByName(String categoryName);
}
