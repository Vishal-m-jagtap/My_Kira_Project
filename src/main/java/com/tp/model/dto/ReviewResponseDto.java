package com.tp.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponseDto {
    private int id;
    private int rating;
    private String comment;
    private String userName;
    private String productName;
    private List<String> imagePaths;
}
