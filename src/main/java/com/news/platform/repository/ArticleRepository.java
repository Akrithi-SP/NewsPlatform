package com.news.platform.repository;

import com.news.platform.entity.Article;
import com.news.platform.enums.ArticleType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    @Query("""
    SELECT a FROM Article a
    LEFT JOIN a.tags t
    WHERE (:categoryIds IS NULL OR a.category.id IN :categoryIds)
    AND (:tagNames IS NULL OR t.name IN :tagNames)
    AND (:authorName IS NULL OR a.author.name = :authorName)
    ORDER BY a.publishDate DESC
""")
    List<Article> findFiltered(List<Long> categoryIds, List<String> tagNames, String authorName, Pageable pageable);

}
