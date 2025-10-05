package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.ReviewDto;
import com.tp.model.dto.ReviewResponseDto;
import com.tp.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/review")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping("/getReviesByProduct")
    public ResponseEntity<ResponseDto>getAllReviewByProduct(@RequestParam int productId){
        List<ReviewDto>reviewDtos=reviewService.getAllReviewByProduct(productId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(), Constant.All_REVIEWS_OF_PRODUCT_FETCHED_SUCCESS,reviewDtos));
    }
    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addReviewWithImages(
            @RequestPart("reviewDto") ReviewDto reviewDto,
            @RequestPart("images") List<MultipartFile> images) throws IOException {

        ReviewResponseDto responseDto = reviewService.addReview(reviewDto, images);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto<>(HttpStatus.OK.value(), Constant.REVIEW_ADDED_SUCCESSFULLY, responseDto));
    }

    @DeleteMapping("/delete/{userId}/{productId}")
    public ResponseEntity<String> deleteReview(
            @PathVariable Integer userId,
            @PathVariable Integer productId) {

        reviewService.deleteReviewByUserIdAndProductId(userId, productId);
        return new ResponseEntity<>("Review deleted successfully", HttpStatus.OK);
    }

    @GetMapping("/getAll/{userId}")
    public ResponseEntity<ResponseDto<List<ReviewResponseDto>>> getAllReviewsByUserId(@PathVariable Integer userId) {
        List<ReviewResponseDto> reviews = reviewService.getAllReviewsByUserId(userId);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.REVIEWS_FETCHED_SUCCESSFULLY, reviews));
    }

    @PutMapping("/update/{reviewId}")
    public ResponseEntity<ResponseDto<ReviewResponseDto>> updateReview(
            @PathVariable Integer reviewId,
            @RequestBody ReviewDto reviewDto) {

        ReviewResponseDto updatedReview = reviewService.updateReview(reviewId, reviewDto);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.REVIEW_UPDATED_SUCCESSFULLY, updatedReview));
    }
}
