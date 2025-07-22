package com.tp.repository;

import com.tp.model.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category,Integer> {

    Category findCategoryByName(String name);
//    Optional<Category> findByName(String name);

//    Page<Category> findByCategoryName(String name, Pageable pageable);

    Category findByName(String categoryName);
}
