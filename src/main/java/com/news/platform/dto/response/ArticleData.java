package com.news.platform.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class ArticleData {
    private String articleId;
    private String published;
    private Author author;
    private Category category;
    private List<String> tags;
    private String title;
    private String subtitle;
    private String hero;
    private String description;
}
