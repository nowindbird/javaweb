package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Article;
import com.blog.service.ArticleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/article")
public class AdminArticleApiController {

    private final ArticleService articleService;

    public AdminArticleApiController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping("/add")
    public Result<Void> addArticle(@RequestBody Article article) {
        boolean success = articleService.addArticle(article);
        if (success) {
            return Result.success("文章添加成功");
        }
        return Result.error("文章添加失败");
    }

    @PostMapping("/update")
    public Result<Void> updateArticle(@RequestBody Article article) {
        boolean success = articleService.updateArticle(article);
        if (success) {
            return Result.success("文章更新成功");
        }
        return Result.error("文章更新失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteArticle(@PathVariable Long id) {
        boolean success = articleService.deleteArticle(id);
        if (success) {
            return Result.success("文章删除成功");
        }
        return Result.error("文章删除失败");
    }
}
