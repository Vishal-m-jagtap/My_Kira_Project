package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.ReviewsAreNotPresentForThisProduct;
import com.tp.model.dto.ReviewDto;
import com.tp.model.entities.Review;
import com.tp.repository.ReviewRepository;
import com.tp.service.ReviewService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<ReviewDto> getAllReviewByProduct(int productId) {
      List<Review>reviews= reviewRepository.findByProductId(productId);
      if(reviews.isEmpty()){
          throw new ReviewsAreNotPresentForThisProduct(ExceptionConstant.REVIEWS_ARE_NOT_PRESENT_FOR_THIS_PRODUCT);
      }
      return reviews.stream()
              .map(review -> modelMapper.map(review,ReviewDto.class)).
              collect(Collectors.toList());
    }
}
