package com.tp.service;

import com.tp.model.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    CategoryDto createCategory(CategoryDto categoryDto);
    List<CategoryDto> getAllCategories();

    void deleteCategoryByName(String name);
    CategoryDto updateCategoryByName(String name, CategoryDto updatedCategoryDto);

}
