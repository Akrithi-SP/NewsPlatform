package com.news.platform.dto.request;

import com.news.platform.enums.ArticleType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ArticleRequest {
    @NotNull(message = "Title cannot be null")
    private String title;

    private String subTitle;

    private String articleImage;

    @NotNull(message = "Article type cannot be null")
    private ArticleType articleType;

    @NotNull(message = "Description cannot be null")
    private String description;

    private String mediaUrl;

    @NotNull(message = "category Id cannot be null")
    private Long category;

    @NotNull(message = "Author ID cannot be null")
    private Long author;

    @NotNull(message = "Tag IDs cannot be null")
    private List<String> tags;

    private LocalDate publishDate;
}