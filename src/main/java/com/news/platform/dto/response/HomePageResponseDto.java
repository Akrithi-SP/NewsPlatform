package com.news.platform.dto.response;

import lombok.Data;

@Data
public class HomePageResponseDto {
    private int status;
    private String message;
    private HomePageData data;
}
