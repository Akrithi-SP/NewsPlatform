package com.news.platform.dto.response;

import lombok.Data;

@Data
public class ArticleResponseDto {
    private int status;
    private String message;
    private ArticleData data;

    public ArticleResponseDto(ArticleData articleData, String articleFetchedSuccessfully, int i) {
        this.data = articleData;
        this.message = articleFetchedSuccessfully;
        this.status = i;
    }
}
