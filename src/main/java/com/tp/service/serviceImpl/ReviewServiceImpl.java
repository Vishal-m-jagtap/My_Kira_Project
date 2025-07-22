package com.tp.service.serviceImpl;

import com.tp.constants.ExceptionConstant;
import com.tp.exceptions.ProductNotFoundException;
import com.tp.exceptions.ReviewNotFoundException;
import com.tp.exceptions.ReviewsAreNotPresentForThisProduct;
import com.tp.exceptions.UserNotFoundException;
import com.tp.model.dto.ReviewDto;
import com.tp.model.dto.ReviewResponseDto;
import com.tp.model.entities.Product;
import com.tp.model.entities.Review;
import com.tp.model.entities.User;
import com.tp.repository.ProductRepository;
import com.tp.repository.ReviewRepository;
import com.tp.repository.UserRepository;
import com.tp.service.ReviewService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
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
    @Override
    public ReviewResponseDto addReview(ReviewDto dto, List<MultipartFile> images) throws IOException {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND));
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(ExceptionConstant.PRODUCT_NOT_FOUND));

        Review review = new Review();
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        review.setProduct(product);
        review.setUser(user);

        List<String> paths = new ArrayList<>();
        for (MultipartFile file : images) {
            if (!file.isEmpty()) {
                String path = saveFileToLocal(file);
                paths.add(path);
            }
        }
        review.setImagePaths(paths);
        Review savedReview = reviewRepository.save(review);

        return new ReviewResponseDto(
                savedReview.getId(),
                savedReview.getRating(),
                savedReview.getComment(),
                user.getName(),
                product.getName(),
                paths
        );
    }

    @Override
    public void deleteReviewByUserIdAndProductId(Integer userId, Integer productId) {
        boolean exists = reviewRepository.existsByUserIdAndProductId(userId, productId);
        if (!exists) {
            throw new ReviewNotFoundException(ExceptionConstant.REVIEW_NOT_FOUND);
        }
        reviewRepository.deleteByUserIdAndProductId(userId, productId);
    }

    private String saveFileToLocal(MultipartFile file) throws IOException {
        String uploadDir = System.getProperty("user.home") + "/review-images/";
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return fileName;
    }

    @Override
    public List<ReviewResponseDto> getAllReviewsByUserId(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(ExceptionConstant.USER_NOT_FOUND));

        List<Review> reviews = reviewRepository.findByUserId(userId);
        if (reviews.isEmpty()) {
            throw new ReviewNotFoundException(ExceptionConstant.REVIEW_NOT_FOUND);
        }

        List<ReviewResponseDto> responseList = new ArrayList<>();
        for (Review review : reviews) {
            ReviewResponseDto dto = new ReviewResponseDto(
                    review.getId(),
                    review.getRating(),
                    review.getComment(),
                    user.getName(),
                    review.getProduct().getName(),
                    review.getImagePaths()
            );
            responseList.add(dto);
        }

        return responseList;
    }

    @Override
    public ReviewResponseDto updateReview(Integer reviewId, ReviewDto dto) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ReviewNotFoundException(ExceptionConstant.REVIEW_NOT_FOUND));

        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        Review updatedReview = reviewRepository.save(review);

        return new ReviewResponseDto(
                updatedReview.getId(),
                updatedReview.getRating(),
                updatedReview.getComment(),
                updatedReview.getUser().getName(),
                updatedReview.getProduct().getName(),
                updatedReview.getImagePaths()
        );
    }


}

