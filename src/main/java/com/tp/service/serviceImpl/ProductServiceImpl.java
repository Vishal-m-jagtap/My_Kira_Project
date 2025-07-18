package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CategoryNotFoundException;
import com.tp.exceptions.ProductNotFoundException;
import com.tp.model.dto.ProductDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.Product;
import com.tp.repository.CategoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Override
    public Page<ProductDto> getProductsByCategory(String name, int page, int size) {
        Category category = categoryRepository.findCategoryByName(name);
        if (category == null) {
            throw new CategoryNotFoundException(ExceptionConstant.CATEGORY_NOT_FOUND);
        }
        Page<Product> productPage = productRepository.findByCategory(category, PageRequest.of(page, size));
        return productPage.map(product -> modelMapper.map(product, ProductDto.class));
    }

    @Override
    public Page<ProductDto> findByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepository.findByName(name, pageable);

        if (productPage.isEmpty()) {
            throw new ProductNotFoundException(ExceptionConstant.PRODUCT_NOT_FOUND);
        }
        return productPage.map(product -> modelMapper.map(product, ProductDto.class));
    }

    @Override
    public void DeleteProductByName(String name) {
        Optional<Product> product = productRepository.findByName(name);

        if (product.isEmpty()) {
            throw new ProductNotFoundException(ExceptionConstant.PRODUCT_NOT_FOUND);
        }
        productRepository.delete(product.get());
    }



}
