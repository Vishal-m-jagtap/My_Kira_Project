package com.tp.controller;

import com.tp.constants.Constant;
import com.tp.model.dto.CategoryDto;
import com.tp.model.dto.ResponseDto;
import com.tp.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping("/createCategory")
    public ResponseEntity<ResponseDto>createCategory(@RequestBody CategoryDto categoryDto){
        CategoryDto categoryDto1=categoryService.createCategory(categoryDto);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(), Constant.CATEGORY_CREATED_SUCCESS,categoryDto1));
    }
    @GetMapping("/getBrandsByCategory")
    public ResponseEntity<ResponseDto>getBrandsByCategory(@RequestParam String name){
        List<String>brands=categoryService.getBrandsByCategory(name);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(HttpStatus.OK.value(),Constant.ALL_BRANDS_FETCHED_SUCCESS,brands));
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<ResponseDto<List<CategoryDto>>> getAllCategories() {
        List<CategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.ALL_CATEGORY_FETCH_SUCCESS, categories));
    }

    @DeleteMapping("/deleteCategory")
    public ResponseEntity<ResponseDto> deleteCategoryByName(@RequestParam String name){
        categoryService.deleteCategoryByName(name);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto<>(HttpStatus.OK.value(), Constant.CATEGORY_DELETED_SUCCESS,null));
    }
    @PutMapping("/{name}")
    public ResponseEntity<ResponseDto<CategoryDto>> updateCategoryByName(@PathVariable String name, @Valid
                @RequestBody CategoryDto updatedCategoryDto) {
        CategoryDto updatedCategory = categoryService.updateCategoryByName(name, updatedCategoryDto);
        return ResponseEntity.ok(new ResponseDto<>(HttpStatus.OK.value(), Constant.CATEGORY_UPDATED_SUCCESS, updatedCategory));
    }


}
