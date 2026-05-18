package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Article;
import com.blog.entity.ArticleTag;
import com.blog.entity.Category;
import com.blog.entity.Tag;
import com.blog.mapper.ArticleMapper;
import com.blog.mapper.ArticleTagMapper;
import com.blog.service.ArticleService;
import com.blog.service.CategoryService;
import com.blog.service.TagService;
import com.blog.utils.MarkdownUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final CategoryService categoryService;
    private final TagService tagService;
    private final ArticleTagMapper articleTagMapper;

    public ArticleServiceImpl(CategoryService categoryService, TagService tagService, ArticleTagMapper articleTagMapper) {
        this.categoryService = categoryService;
        this.tagService = tagService;
        this.articleTagMapper = articleTagMapper;
    }

    @Override
    public Page<Article> getArticlePage(int pageNum, int pageSize, String keyword, Long categoryId, Long tagId) {
        Page<Article> page = new Page<>(pageNum, pageSize);
        Page<Article> articlePage = baseMapper.selectArticlePage(page, keyword, categoryId, tagId);
        articlePage.getRecords().forEach(this::loadCategoryAndTags);
        return articlePage;
    }

    @Override
    public Article getArticleById(Long id) {
        Article article = baseMapper.selectArticleDetail(id);
        loadCategoryAndTags(article);
        return article;
    }

    @Override
    public Article getArticleBySlug(String slug) {
        Article article = baseMapper.selectArticleBySlug(slug);
        loadCategoryAndTags(article);
        return article;
    }

    @Override
    public List<Article> getArticlesByCategory(Long categoryId) {
        List<Article> articles = baseMapper.selectArticlesByCategory(categoryId);
        articles.forEach(this::loadCategoryAndTags);
        return articles;
    }

    @Override
    public List<Article> getArticlesByTag(Long tagId) {
        List<Article> articles = baseMapper.selectArticlesByTag(tagId);
        articles.forEach(this::loadCategoryAndTags);
        return articles;
    }

    @Override
    public List<Article> getRecommendArticles(Integer limit) {
        List<Article> articles = baseMapper.selectRecommendArticles(limit);
        articles.forEach(this::loadCategoryAndTags);
        return articles;
    }

    @Override
    public List<Article> getArchiveArticles() {
        return baseMapper.selectArchiveArticles();
    }

    @Override
    @Transactional
    public boolean addArticle(Article article) {
        if (article.getSummary() == null || article.getSummary().isEmpty()) {
            String summary = article.getContent().length() > 200 
                    ? article.getContent().substring(0, 200) + "..." 
                    : article.getContent();
            article.setSummary(summary);
        }
        article.setReadTime(MarkdownUtils.calculateReadTime(article.getContent()));
        
        if (baseMapper.insert(article) > 0) {
            saveArticleTags(article.getId(), article.getTagIds());
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean updateArticle(Article article) {
        if (article.getSummary() == null || article.getSummary().isEmpty()) {
            String summary = article.getContent().length() > 200 
                    ? article.getContent().substring(0, 200) + "..." 
                    : article.getContent();
            article.setSummary(summary);
        }
        article.setReadTime(MarkdownUtils.calculateReadTime(article.getContent()));
        
        if (baseMapper.updateById(article) > 0) {
            articleTagMapper.delete(new LambdaQueryWrapper<ArticleTag>()
                    .eq(ArticleTag::getArticleId, article.getId()));
            saveArticleTags(article.getId(), article.getTagIds());
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean deleteArticle(Long id) {
        articleTagMapper.delete(new LambdaQueryWrapper<ArticleTag>()
                .eq(ArticleTag::getArticleId, id));
        return baseMapper.deleteById(id) > 0;
    }

    @Override
    public void incrementViewCount(Long id) {
        Article article = baseMapper.selectById(id);
        if (article != null) {
            article.setViewCount(article.getViewCount() + 1);
            baseMapper.updateById(article);
        }
    }

    @Override
    public Integer getArticleCount() {
        return Math.toIntExact(baseMapper.selectCount(new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, 1)));
    }

    @Override
    public Integer getArticleCountByCategory(Long categoryId) {
        return Math.toIntExact(baseMapper.selectCount(new LambdaQueryWrapper<Article>()
                .eq(Article::getCategoryId, categoryId)
                .eq(Article::getStatus, 1)));
    }

    @Override
    public Integer getArticleCountByTag(Long tagId) {
        List<ArticleTag> articleTags = articleTagMapper.selectList(
                new LambdaQueryWrapper<ArticleTag>().eq(ArticleTag::getTagId, tagId));
        return articleTags.size();
    }

    private void loadCategoryAndTags(Article article) {
        if (article != null) {
            if (article.getCategoryId() != null) {
                Category category = categoryService.getCategoryById(article.getCategoryId());
                article.setCategory(category);
            }
            List<Tag> tags = tagService.getTagsByArticleId(article.getId());
            article.setTags(tags);
        }
    }

    private void saveArticleTags(Long articleId, Long[] tagIds) {
        if (tagIds != null && tagIds.length > 0) {
            Arrays.stream(tagIds).forEach(tagId -> {
                ArticleTag articleTag = ArticleTag.builder()
                        .articleId(articleId)
                        .tagId(tagId)
                        .build();
                articleTagMapper.insert(articleTag);
            });
        }
    }
}
