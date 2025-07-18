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
import com.tp.service.ProductService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final CategoryService categoryService;
    private final ModelMapper modelMapper;
    private final InventoryRepository inventoryRepository;

    public void addProductWithImage(ProductDto dto, MultipartFile imageFile, Principal principal) throws IOException {
        // Check if user is Admin (pseudo-code)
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

