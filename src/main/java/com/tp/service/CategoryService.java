package com.tp.service;

import com.tp.model.dto.CategoryDto;

public interface CategoryService {
    CategoryDto createCategory(CategoryDto categoryDto);

    void deleteCategoryByName(String name);
    CategoryDto updateCategoryByName(String name, CategoryDto updatedCategoryDto);

}
