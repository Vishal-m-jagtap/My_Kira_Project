package com.tp.service;

import com.tp.model.dto.AddressDto;
import jakarta.validation.Valid;

public interface AddressService {
    AddressDto getAddressByUserId(int userId);

    AddressDto updateAddressByUserId(int userId, @Valid AddressDto addressDto);

    interface CartItemService {
        void deleteCartItemByProductId(int userId, int productId);
    }
}
