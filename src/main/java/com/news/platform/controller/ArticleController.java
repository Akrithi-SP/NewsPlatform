package com.news.platform.controller;

import com.news.platform.dto.request.ArticleRequest;
import com.news.platform.dto.response.ArticleResponseDto;
import com.news.platform.dto.response.HomePageResponseDto;
import com.news.platform.entity.Article;
import com.news.platform.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    // API to fetch article details by articleId
    @GetMapping(value = "/{articleId}",produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ArticleResponseDto> getArticleById(@PathVariable Long articleId) {
        ArticleResponseDto response = articleService.getArticleById(articleId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }


    // API to fetch articles based on filters for homePage

    /** To fetch API details, refer to the insert script for request parameters.
     * @param categoryIds List of category IDs to filter articles by
     * @param tagName List of tag names to filter articles by
     * @param authorName Name of the author to filter articles by
     * @param page Page number for pagination
     * @param size Number of articles per page
     * @return ResponseEntity containing the list of articles and status code
     */
    @GetMapping("/list")
    public ResponseEntity<HomePageResponseDto> getArticles(
            @RequestParam(value = "categoryId", required = false) List<Long> categoryIds,
            @RequestParam(value = "tag", required = false) List<String> tagName,
            @RequestParam(value = "authorName", required = false) String authorName,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        HomePageResponseDto response = articleService.getArticles(categoryIds, tagName, authorName, page, size);

        return ResponseEntity.ok(response);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @Operation(summary = "Create a new article",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Sample Article Request",
                                    value = """
                                            {
                                              "title": "Sample Article Title",
                                              "description": "This is the content of the sample article.",
                                              "author": 1,
                                              "category": 2,
                                              "tags": ["AI"],
                                              "articleType": "AUDIO"
                                            }"""
                            )
                    )
            )
    )
    public ResponseEntity<Article> createArticle(@Valid  @RequestBody ArticleRequest articleRequest) {
        return ResponseEntity.ok(articleService.createArticle(articleRequest));
    }
}