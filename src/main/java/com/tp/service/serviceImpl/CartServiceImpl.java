package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.CartIsEmpty;
import com.tp.model.dto.CartDto;
import com.tp.model.entities.Cart;
import com.tp.repository.CartRepository;
import com.tp.service.CartService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final ModelMapper modelMapper;

    @Override
    public CartDto viewCartByUserId(int userId) {
        Optional<Cart> cart=cartRepository.findByUserId(userId);
        if (cart==null){
            throw new CartIsEmpty(ExceptionConstant.CART_IS_EMPTY);
        }
        return modelMapper.map(cart,CartDto.class);
    }
}
