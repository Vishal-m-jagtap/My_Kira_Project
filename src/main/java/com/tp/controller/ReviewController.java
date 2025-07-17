package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.ResponseDto;
import com.tp.model.dto.ReviewDto;
import com.tp.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
}
