package com.news.platform.dto.response;

import lombok.Data;

@Data
public class CategoriesResponseDTO {
    private int status;
    private String message;
    private CategoryData data;
}
