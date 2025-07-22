package com.tp.service;

import com.tp.model.dto.ReviewDto;
import com.tp.model.dto.ReviewResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ReviewService {
    List<ReviewDto> getAllReviewByProduct(int productId);
    ReviewResponseDto addReview(ReviewDto dto, List<MultipartFile> images) throws IOException;

    void deleteReviewByUserIdAndProductId(Integer userId, Integer productId);

    List<ReviewResponseDto> getAllReviewsByUserId(Integer userId);

    ReviewResponseDto updateReview(Integer reviewId, ReviewDto dto);


}
