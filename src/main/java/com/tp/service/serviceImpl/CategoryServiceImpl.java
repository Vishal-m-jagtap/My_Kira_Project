package com.tp.service.serviceImpl;

import com.tp.model.dto.CategoryDto;
import com.tp.model.entities.Category;
import com.tp.repository.CategoryRepository;
import com.tp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category=modelMapper.map(categoryDto,Category.class);
       Category category1= categoryRepository.save(category);
        return modelMapper.map(category1,CategoryDto.class);
    }
}
