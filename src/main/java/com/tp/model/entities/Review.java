package com.tp.model.entities;

import com.tp.model.baseEntities.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int rating;
    private String comment;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "review_image_paths", joinColumns = @JoinColumn(name = "review_id"))
    @Column(name = "image_path")
    private List<String> imagePaths;

}
