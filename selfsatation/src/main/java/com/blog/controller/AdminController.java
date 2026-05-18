package com.blog.controller;

import com.blog.entity.Article;
import com.blog.entity.Category;
import com.blog.entity.Tag;
import com.blog.service.ArticleService;
import com.blog.service.CategoryService;
import com.blog.service.TagService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final TagService tagService;

    public AdminController(ArticleService articleService, CategoryService categoryService, TagService tagService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    @GetMapping
    public String adminIndex(Model model) {
        int articleCount = articleService.getArticleCount();
        int categoryCount = categoryService.getAllCategories().size();
        int tagCount = tagService.getAllTags().size();

        model.addAttribute("articleCount", articleCount);
        model.addAttribute("categoryCount", categoryCount);
        model.addAttribute("tagCount", tagCount);

        return "admin/index";
    }

    @GetMapping("/article")
    public String articleList(Model model,
                             @RequestParam(defaultValue = "1") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) String keyword,
                             @RequestParam(required = false) Integer status) {
        
        List<Article> articles = articleService.getArticlePage(page, size, keyword, null, null).getRecords();
        model.addAttribute("articles", articles);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);

        return "admin/article-list";
    }

    @GetMapping("/article/add")
    public String articleAdd(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);
        return "admin/article-add";
    }

    @GetMapping("/article/edit/{id}")
    public String articleEdit(@PathVariable Long id, Model model) {
        Article article = articleService.getArticleById(id);
        List<Category> categories = categoryService.getAllCategories();
        List<Tag> tags = tagService.getAllTags();
        
        if (article.getTags() != null) {
            Long[] tagIds = article.getTags().stream()
                    .map(Tag::getId)
                    .toArray(Long[]::new);
            article.setTagIds(tagIds);
        }
        
        model.addAttribute("article", article);
        model.addAttribute("categories", categories);
        model.addAttribute("tags", tags);
        return "admin/article-edit";
    }
}
