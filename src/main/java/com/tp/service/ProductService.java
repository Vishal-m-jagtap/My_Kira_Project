package com.tp.service;

import com.tp.model.dto.BrandRatingDTO;
import com.tp.model.dto.ProductDto;
import com.tp.model.dto.ProductUpdateDto;
import com.tp.model.dto.UpdateImageDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    Page<ProductDto> getProductsByBrand(int page, int size, String brand);

    Page<ProductDto> getProducts(int page, int size);

    ProductDto updateProduct(int id, ProductUpdateDto productUpdateDto);

    ProductDto updateImage(UpdateImageDto imageDto);

    Page<ProductDto> getProductsByCategory(String name, int page, int size);

    Page<ProductDto> findByName(String name, int page, int size);

    void DeleteProductByName(String name);

    List<BrandRatingDTO> getTopBrandsByCategory(int categoryId);
}
