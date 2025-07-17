package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CategoryNotFoundException;
import com.tp.exceptions.ProductNotFoundException;
import com.tp.exceptions.ProductsNotAvailable;
import com.tp.exceptions.ProductsWithThisBrandNotAvailable;
import com.tp.model.dto.BrandRatingDTO;
import com.tp.model.dto.ProductDto;
import com.tp.model.dto.ProductUpdateDto;
import com.tp.model.dto.UpdateImageDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.Product;
import com.tp.repository.CategoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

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
    public List<BrandRatingDTO> getTopBrandsByCategory(int categoryId) {
        return productRepository.findBrandsByCategoryOrderByAvgRatingDesc(categoryId);
    }












    @Override
    public Page<ProductDto> getProductsByBrand(int page, int size, String brand) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        Page<Product> products = productRepository.findAllByBrandIgnoreCase(brand, pageable);
        if (products.isEmpty()){
            throw new ProductsWithThisBrandNotAvailable(ExceptionConstant.PRODUCTS_WITH_THIS_BRAND_NOT_AVAILABLE);
        }
        return products.map(product -> modelMapper.map(product, ProductDto.class));
    }

    @Override
    public Page<ProductDto> getProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        Page<Product> products = productRepository.findAll(pageable);
        if (products.isEmpty()){
            throw new ProductsWithThisBrandNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
        }
        return products.map(product -> modelMapper.map(product, ProductDto.class));
    }


        @Override
        public ProductDto updateProduct(int id, ProductUpdateDto productDto) {
            Optional<Product> optionalProduct = productRepository.findById(id);

            if (optionalProduct.isPresent()) {
                Product product = optionalProduct.get();

                modelMapper.map(productDto, product);

                Product updated = productRepository.save(product);
                return modelMapper.map(updated, ProductDto.class);
            } else {
                throw new ProductsNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
            }
        }


        @Override
        public ProductDto updateImage(UpdateImageDto dto) {
            Product product = productRepository.findById(dto.getId())
                    .orElseThrow(() -> new ProductsNotAvailable("Product not found"));

            product.setImage(dto.getImage());

            Product updated = productRepository.save(product);
            return modelMapper.map(updated, ProductDto.class);
        }

    }



