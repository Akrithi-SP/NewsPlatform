package com.news.platform.service;

import com.news.platform.dto.request.ArticleRequest;
import com.news.platform.dto.response.ArticleData;
import com.news.platform.dto.response.ArticlePreview;
import com.news.platform.dto.response.ArticleResponseDto;
import com.news.platform.dto.response.Author;
import com.news.platform.dto.response.Category;
import com.news.platform.dto.response.HomePageData;
import com.news.platform.dto.response.HomePageResponseDto;
import com.news.platform.entity.Article;
import com.news.platform.entity.Tag;
import com.news.platform.repository.ArticleRepository;
import com.news.platform.repository.AuthorRepository;
import com.news.platform.repository.CategoryRepository;
import com.news.platform.repository.TagRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private AuthorRepository authorRepository;

    public Article createArticle(ArticleRequest articleRequest) {
        Article article = new Article();
        BeanUtils.copyProperties(articleRequest, article);
        // Map tag names to Tag entities
        List<Tag> tags = articleRequest.getTags().stream()
                .map(tagName -> tagRepository.findByName(tagName)
                        .orElseGet(() -> {
                            Tag newTag = new Tag();
                            newTag.setName(tagName);
                            return tagRepository.save(newTag);
                        }))
                .collect(Collectors.toList());

        article.setTags(tags);
        return articleRepository.save(article);
    }

    public ArticleResponseDto getArticleById(Long id) {
        Optional<Article> optionalArticle = articleRepository.findById(id);

        optionalArticle.orElseThrow(() -> new NoSuchElementException("Article not found"));

        Article article = optionalArticle.get();

        // Map Author
        Author authorDto = new Author();
        authorDto.setAuthorId(String.valueOf(article.getAuthor().getId()));
        authorDto.setAuthorName(article.getAuthor().getName());
        authorDto.setAuthorImage(article.getAuthor().getImage());

        // Map Category
        Category categoryDto = new Category();
        categoryDto.setCategoryId(String.valueOf(article.getCategory().getId()));
        categoryDto.setCategoryName(article.getCategory().getName());

        // Map ArticleData
        ArticleData articleData = new ArticleData();
        articleData.setArticleId(String.valueOf(article.getId()));
        articleData.setTitle(article.getTitle());
        articleData.setSubtitle(article.getSubTitle());
        articleData.setDescription(article.getDescription());
        articleData.setHero(article.getArticleImage());
        articleData.setPublished(article.getPublishDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        articleData.setTags(article.getTags().stream().map(Tag::getName).toList());
        articleData.setAuthor(authorDto);
        articleData.setCategory(categoryDto);

        return new ArticleResponseDto(articleData, "Article fetched successfully", 200);
    }


    public HomePageResponseDto getArticles(List<Long> categoryIds, List<String> tagNames, String authorName, int page, int size)
    {
        // Assuming this is a JPA method in ArticleRepository
        List<Article> articles = articleRepository.findFiltered(categoryIds, tagNames, authorName, PageRequest.of(page - 1, size));

        List<ArticlePreview> articlePreviews = articles.stream().map(article -> {
            ArticlePreview preview = new ArticlePreview();
            preview.setArticleId(String.valueOf(article.getId()));
            preview.setTitle(article.getTitle());
            preview.setHero(article.getArticleImage());
            preview.setTags(article.getTags().stream().map(Tag::getName).collect(Collectors.toList()));
            preview.setAuthorId(String.valueOf(article.getAuthor().getId()));
            preview.setCategoryId(String.valueOf(article.getCategory().getId()));
            preview.setArticleType(article.getArticleType().getValue());
            return preview;
        }).collect(Collectors.toList());

        HomePageData data = new HomePageData();
        data.setArticles(articlePreviews);
        data.setAuthorName(authorName);
        data.setCategoryId(categoryIds != null ? categoryIds.stream().map(String::valueOf).toList().toString() : null);
        data.setPage(page);
        data.setTag(tagNames != null ? String.join(",", tagNames) : null);

        HomePageResponseDto response = new HomePageResponseDto();
        response.setData(data);
        response.setMessage("Articles fetched successfully");
        response.setStatus(200);

        return response;
    }
}