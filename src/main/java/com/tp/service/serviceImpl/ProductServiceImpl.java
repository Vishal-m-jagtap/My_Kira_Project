package com.tp.service.serviceImpl;

import com.tp.exceptions.ProductAlreadyExist;
import com.tp.exceptions.UnauthorizedException;
import com.tp.model.dto.ProductDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.Inventory;
import com.tp.model.entities.Product;
import com.tp.repository.CategoryRepository;
import com.tp.repository.InventoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.repository.UserRepository;
import com.tp.service.CategoryService;
import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CategoryNotFoundException;
import com.tp.exceptions.ProductNotFoundException;
import com.tp.model.dto.ProductDto;
import com.tp.model.entities.Category;
import com.tp.model.entities.Product;
import com.tp.repository.CategoryRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.ProductService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.Optional;
import org.springframework.data.domain.Page;

import java.util.Optional;


@Service
@RequiredArgsConstructor
@AllArgsConstructor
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



    private final UserRepository userRepository;
//    private final ProductRepository productRepository;
  //  private final CategoryRepository categoryRepository;
    private final CategoryService categoryService;
  //  private final ModelMapper modelMapper;
    private final InventoryRepository inventoryRepository;

    public void addProductWithImage(ProductDto dto, MultipartFile imageFile, Principal principal) throws IOException {
//         Check if user is Admin (pseudo-code)
        if (!isAdmin(principal)) {
            throw new UnauthorizedException("Only admin can add products");
        }

        // Check if product already exists
        Optional<Product> existing = productRepository.findByNameAndBrand(dto.getName(), dto.getBrand());
        if (existing.isPresent()) {
            throw new ProductAlreadyExist("Product with given name and brand already exists");
        }

        // Find category
        Category category = categoryRepository.findByName(dto.getCategoryName());
        if (category == null) {
            throw new RuntimeException("Category not found");
        }

        // Create Product entity
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setBrand(dto.getBrand());
        product.setQuantity(dto.getQuantity());
        product.setCategory(category);
        product.setDiscount(dto.getDiscount());
        product.setMaxPurchaseQuantity(dto.getMaxPurchaseQuantity());
        product.setRating(dto.getRating());
        product.setImage(imageFile.getBytes());

        // Create Inventory and link it
        Inventory inventory = new Inventory();
        inventory.setAvailableStock(dto.getQuantity());
        inventory.setReservedStock(0);
        inventory.setProduct(product);
        product.setInventory(inventory);

        // Save product (cascades to inventory)
        productRepository.save(product);
    }

    private boolean isAdmin(Principal principal) {
        // Validate user from database using email or username
        // Assume pseudo-code for now
        return true;
    }

    // You can keep your old addProduct() method here if needed (commented or active)

}

