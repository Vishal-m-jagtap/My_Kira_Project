package com.tp.repository;

import com.tp.model.entities.Review;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    @Transactional
    void deleteByUserIdAndProductId(Integer userId, Integer productId);

    boolean existsByUserIdAndProductId(Integer userId, Integer productId);

    List<Review> findByUserId(Integer userId);


    List<Review> findByProductId(int productId);
}
