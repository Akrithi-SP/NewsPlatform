package com.news.platform.controller;

import com.news.platform.dto.request.CategoryRequest;
import com.news.platform.dto.response.CategoriesResponseDTO;
import com.news.platform.entity.Category;
import com.news.platform.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
    @RequestMapping("/api/categories")
    public class CategoryController {

        @Autowired
        private CategoryService categoryService;

        @PostMapping(consumes = "application/json")
        public ResponseEntity<Category> createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
            return ResponseEntity.ok(categoryService.createCategory(categoryRequest));
        }

        // API to fetch all categories
        @GetMapping
        public ResponseEntity<CategoriesResponseDTO> getCategories() {
            return  ResponseEntity.ok(categoryService.getCategories());
        }

}