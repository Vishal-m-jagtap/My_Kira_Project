package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CanNotPurchaseMoreThenMaxQuantity;
import com.tp.exceptions.CartIsNotPresent;
import com.tp.exceptions.InsufficientStock;
import com.tp.exceptions.ProductsNotAvailable;
import com.tp.model.dto.CartDto;
import com.tp.model.dto.CartItemDto;
import com.tp.model.entities.Cart;
import com.tp.model.entities.CartItem;
import com.tp.model.entities.Inventory;
import com.tp.model.entities.Product;
import com.tp.repository.CartRepository;
import com.tp.repository.ProductRepository;
import com.tp.service.CartItemService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final ModelMapper modelMapper;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Override
    public CartDto addItems(CartItemDto cartItemDto) {
        Optional<Cart> cartOptional = cartRepository.findById(cartItemDto.getCartId());
        if (!cartOptional.isPresent()) {
            throw new CartIsNotPresent(ExceptionConstant.CART_IS_NOT_PRESENT);
        }
        Cart cart = cartOptional.get();
        List<CartItem> cartItemList = cart.getCartItems();

        Optional<Product> productOptional = productRepository.findById(cartItemDto.getProductId());
        if (!productOptional.isPresent()){
            throw new ProductsNotAvailable(ExceptionConstant.PRODUCTS_NOT_AVAILABLE);
        }
        Product product=productOptional.get();
        int requestedQuantity = cartItemDto.getQuantity();

        if (requestedQuantity > product.getMaxPurchaseQuantity()) {
            throw new CanNotPurchaseMoreThenMaxQuantity("Cannot purchase more than "
                    + product.getMaxPurchaseQuantity() +
                    " units of product: " + product.getName());
        }

        Inventory inventory = product.getInventory();
        if (requestedQuantity > inventory.getAvailableStock()) {
            throw new InsufficientStock("Not enough stock available for product: "
                    + product.getName() + ". Available: "
                    + inventory.getAvailableStock());
        }

        cartItemList.add(modelMapper.map(cartItemDto, CartItem.class));
        cartRepository.save(cart);

        List<CartItemDto> cartItemDtos = cartItemList.stream()
                .map(cartItem -> modelMapper.map(cartItem, CartItemDto.class))
                .collect(Collectors.toList());

        double totalPrice = cartItemList.stream()
                .mapToDouble(item ->
                        (item.getProduct().getPrice() - item.getProduct().getDiscount())
                                * item.getQuantity())
                .sum();

        CartDto cartDto = modelMapper.map(cart, CartDto.class);
        cartDto.setCartItems(cartItemDtos);
        cartDto.setTotalPrice(totalPrice);

        return cartDto;
    }

}
