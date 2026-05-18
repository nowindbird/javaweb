package com.blog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.entity.Article;

import java.util.List;

public interface ArticleService {

    Page<Article> getArticlePage(int pageNum, int pageSize, String keyword, Long categoryId, Long tagId);

    Article getArticleById(Long id);

    Article getArticleBySlug(String slug);

    List<Article> getArticlesByCategory(Long categoryId);

    List<Article> getArticlesByTag(Long tagId);

    List<Article> getRecommendArticles(Integer limit);

    List<Article> getArchiveArticles();

    boolean addArticle(Article article);

    boolean updateArticle(Article article);

    boolean deleteArticle(Long id);

    void incrementViewCount(Long id);

    Integer getArticleCount();

    Integer getArticleCountByCategory(Long categoryId);

    Integer getArticleCountByTag(Long tagId);
}
