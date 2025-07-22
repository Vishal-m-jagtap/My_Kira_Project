package com.tp.service;

import com.tp.model.dto.CartDto;

public interface CartService {
    CartDto viewCartByUserId(int userId);
}
