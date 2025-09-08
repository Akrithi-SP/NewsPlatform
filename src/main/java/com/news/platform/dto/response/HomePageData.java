package com.news.platform.dto.response;

import lombok.Data;

import java.util.List;
@Data
public class HomePageData {
    private int page;
    private String categoryId;
    private String tag;
    private String authorName;
    private List<ArticlePreview> articles;
}
