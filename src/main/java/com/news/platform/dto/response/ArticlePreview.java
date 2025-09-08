package com.news.platform.dto.response;

import lombok.Data;

import java.util.List;
@Data
public class ArticlePreview {
    private String title;
    private String hero;
    private String articleId;
    private String categoryId;
    private String authorId;
    private int articleType;
    private List<String> tags;
}
