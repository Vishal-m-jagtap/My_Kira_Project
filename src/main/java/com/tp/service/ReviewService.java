package com.tp.service;

import com.tp.model.dto.ReviewDto;

import java.util.List;

public interface ReviewService {
    List<ReviewDto> getAllReviewByProduct(int productId);
}
