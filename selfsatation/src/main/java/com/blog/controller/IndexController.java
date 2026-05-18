package com.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.entity.Article;
import com.blog.entity.Category;
import com.blog.entity.Comment;
import com.blog.entity.Tag;
import com.blog.service.ArticleService;
import com.blog.service.CategoryService;
import com.blog.service.CommentService;
import com.blog.service.TagService;
import com.blog.utils.MarkdownUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class IndexController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final TagService tagService;
    private final CommentService commentService;

    public IndexController(ArticleService articleService, CategoryService categoryService, 
                          TagService tagService, CommentService commentService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.tagService = tagService;
        this.commentService = commentService;
    }

    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(defaultValue = "1") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(required = false) String keyword,
                        @RequestParam(required = false) Long categoryId,
                        @RequestParam(required = false) Long tagId) {
        
        Page<Article> articlePage = articleService.getArticlePage(page, size, keyword, categoryId, tagId);
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();
        List<Article> recommendArticles = articleService.getRecommendArticles(5);

        model.addAttribute("articles", articlePage.getRecords());
        model.addAttribute("page", articlePage);
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);
        model.addAttribute("recommendArticles", recommendArticles);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("tagId", tagId);

        return "index";
    }

    @GetMapping("/article/{slug}")
    public String articleDetail(@PathVariable String slug, Model model) {
        Article article = articleService.getArticleBySlug(slug);
        if (article == null) {
            return "error/404";
        }

        articleService.incrementViewCount(article.getId());
        String htmlContent = MarkdownUtils.markdownToHtml(article.getContent());
        List<Comment> comments = commentService.getCommentsByArticleId(article.getId());

        model.addAttribute("article", article);
        model.addAttribute("htmlContent", htmlContent);
        model.addAttribute("comments", comments);
        model.addAttribute("commentCount", comments.size());

        return "front/article-detail";
    }

    @GetMapping("/category/{slug}")
    public String category(@PathVariable String slug, Model model) {
        Category category = categoryService.getCategoryBySlug(slug);
        if (category == null) {
            return "error/404";
        }

        List<Article> articles = articleService.getArticlesByCategory(category.getId());
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();

        model.addAttribute("articles", articles);
        model.addAttribute("category", category);
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);

        return "front/category";
    }

    @GetMapping("/tag/{slug}")
    public String tag(@PathVariable String slug, Model model) {
        Tag tag = tagService.getTagBySlug(slug);
        if (tag == null) {
            return "error/404";
        }

        List<Article> articles = articleService.getArticlesByTag(tag.getId());
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();

        model.addAttribute("articles", articles);
        model.addAttribute("tag", tag);
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);

        return "front/tag";
    }

    @GetMapping("/archive")
    public String archive(Model model) {
        List<Article> articles = articleService.getArchiveArticles();
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();

        Map<String, List<Article>> archiveMap = articles.stream()
                .collect(Collectors.groupingBy(article -> {
                    LocalDateTime createdAt = article.getCreatedAt();
                    return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM"));
                }));

        List<Map.Entry<String, List<Article>>> sortedArchive = new ArrayList<>(archiveMap.entrySet());
        sortedArchive.sort((a, b) -> b.getKey().compareTo(a.getKey()));

        model.addAttribute("archive", sortedArchive);
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);

        return "front/archive";
    }

    @GetMapping("/about")
    public String about(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();

        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);

        return "front/about";
    }

    @GetMapping("/login")
    public String login() {
        return "front/login";
    }

    @GetMapping("/403")
    public String forbidden() {
        return "error/403";
    }
}
