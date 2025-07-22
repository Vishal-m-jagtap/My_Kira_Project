package com.tp.service;

import com.tp.model.dto.ProductDto;
import org.springframework.data.domain.Page;

public interface ProductService {
    Page<ProductDto> getProductsByCategory(String name, int page, int size);
    Page<ProductDto> findByName(String name, int page, int size);
    void DeleteProductByName(String name);
}
