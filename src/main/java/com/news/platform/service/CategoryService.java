package com.news.platform.service;

import com.news.platform.dto.request.CategoryRequest;
import com.news.platform.dto.response.CategoriesResponseDTO;
import com.news.platform.dto.response.CategoryData;
import com.news.platform.entity.Category;
import com.news.platform.repository.CategoryRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category createCategory(CategoryRequest categoryRequest) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryRequest, category);
        return categoryRepository.save(category);
    }


    public CategoriesResponseDTO getCategories() {
        List<Category> categoryEntities = categoryRepository.findAll();

        List<com.news.platform.dto.response.Category> categories = categoryEntities.stream().map(entity -> {
            com.news.platform.dto.response.Category dto = new com.news.platform.dto.response.Category();
            dto.setCategoryId(String.valueOf(entity.getId()));
            dto.setCategoryName(entity.getName());
            return dto;
        }).collect(Collectors.toList());

        CategoryData data = new CategoryData();
        data.setCategories(categories);

        CategoriesResponseDTO response = new CategoriesResponseDTO();
        response.setData(data);
        response.setMessage("Categories fetched successfully");
        response.setStatus(200);

        return response;
    }
}
