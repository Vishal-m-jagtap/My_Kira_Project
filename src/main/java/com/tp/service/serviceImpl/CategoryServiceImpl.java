package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.BrandsNotPresent;
import com.tp.exceptions.CategoryNotFoundException;
import com.tp.exceptions.CategoryNotPresent;
import com.tp.model.dto.CategoryDto;
import com.tp.model.dto.UserDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.User;
import com.tp.repository.CategoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category=modelMapper.map(categoryDto,Category.class);
        Category category1= categoryRepository.save(category);
        return modelMapper.map(category1,CategoryDto.class);
    }
    @Override
    public List<String> getBrandsByCategory(String name) {
        Category category = categoryRepository.findByNameIgnoreCase(name);
        if (category == null) {
            throw new CategoryNotPresent(ExceptionConstant.CATEGORY_NOT_PRESENT);
        }

        List<String> brands = productRepository.getBrandsByCategory(name);
        if (brands.isEmpty()) {
            throw new BrandsNotPresent(ExceptionConstant.BRANDS_NOT_PRESENT);
        }

        return brands;
    }
    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryDto> categoryDtoList = new ArrayList<>();

        for (Category category : categories) {
            CategoryDto dto = modelMapper.map(category, CategoryDto.class);
            categoryDtoList.add(dto);
        }

        return categoryDtoList;
    }
    @Override
    public void deleteCategoryByName(String name) {
        Category category=categoryRepository.findCategoryByName(name);
        if (category==null){
            throw new CategoryNotFoundException(ExceptionConstant.CATEGORY_NOT_FOUND);
        }
        categoryRepository.delete(category);
    }
    @Override
    public CategoryDto updateCategoryByName(String name, CategoryDto updatedCategoryDto) {
        Category category = categoryRepository.findCategoryByName(name);
        if (category == null) {
            throw new CategoryNotFoundException(ExceptionConstant.CATEGORY_NOT_FOUND);
        }
        modelMapper.map(updatedCategoryDto, category);
        Category updated = categoryRepository.save(category);
        return modelMapper.map(updated, CategoryDto.class);
    }


}

