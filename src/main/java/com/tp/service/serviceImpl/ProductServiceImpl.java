package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.*;
import com.tp.model.dto.BrandRatingDTO;
import com.tp.model.dto.ProductDto;
import com.tp.model.dto.ProductUpdateDto;
import com.tp.model.dto.UpdateImageDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.Inventory;
import com.tp.model.entities.Product;
import com.tp.repository.CategoryRepository;
import com.tp.repository.InventoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.repository.UserRepository;
import com.tp.service.CategoryService;
import com.tp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.Optional;
import org.springframework.data.domain.Page;

import java.util.Optional;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final CategoryService categoryService;
    private final InventoryRepository inventoryRepository;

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
    public Page<ProductDto> getProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());
        Page<Product> products = productRepository.findAll(pageable);
        if (products.isEmpty()){
            throw new ProductsWithThisBrandNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
        }
        return products.map(product -> modelMapper.map(product, ProductDto.class));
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

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public void DeleteProductByName(String name) {
        Optional<Product> product = productRepository.getByName(name);

        if (product.isEmpty()) {
            throw new ProductNotFoundException(ExceptionConstant.PRODUCT_NOT_FOUND);
        }
        productRepository.delete(product.get());
    }
    public List<BrandRatingDTO> getTopBrandsByCategory(int categoryId) {
        return productRepository.findBrandsByCategoryOrderByAvgRatingDesc(categoryId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public void addProductWithImage(ProductDto dto, MultipartFile imageFile, Principal principal) throws IOException {
        // Check if user is Admin
        if (!isAdmin(principal)) {
            throw new UnauthorizedException(ExceptionConstant.UNAUTHORIZED);
        }

        // Check if product already exists
        Optional<Product> existing = productRepository.findByNameAndBrand(dto.getName(), dto.getBrand());
        if (existing.isPresent()) {
            throw new ProductAlreadyExist(ExceptionConstant.PRODUCT_ALREADY_EXIST);
        }

        // Find category
        Category category = categoryRepository.findByName(dto.getCategoryName());
        if (category == null) {
            throw new RuntimeException(ExceptionConstant.CATEGORY_NOT_FOUND);
        }

        // 4. Map DTO to Product (except image & category)
        Product product = modelMapper.map(dto, Product.class);

        // 5. Set category and image manually
        product.setCategory(category);
        product.setImage(imageFile.getBytes());

        // 6. Map Inventory from dto
        Inventory inventory = new Inventory();
        inventory.setAvailableStock(dto.getQuantity());
        inventory.setReservedStock(0);
        inventory.setProduct(product);        // Set product in inventory
        product.setInventory(inventory);

        // Save product (cascades to inventory)
        productRepository.save(product);
    }

    private boolean isAdmin(Principal principal) {
        return true;
    }

    @PreAuthorize("hasRole('ADMIN')")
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

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ProductDto updateImage(UpdateImageDto dto) {
        Product product = productRepository.findById(dto.getId())
                .orElseThrow(() -> new ProductsNotAvailable("Product not found"));

        product.setImage(dto.getImage());

        Product updated = productRepository.save(product);
        return modelMapper.map(updated, ProductDto.class);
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


}
