package com.tp.service;

import com.tp.model.dto.ProductDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

public interface ProductService {
    public void addProductWithImage(ProductDto dto, MultipartFile imageFile, Principal principal) throws IOException;
}
