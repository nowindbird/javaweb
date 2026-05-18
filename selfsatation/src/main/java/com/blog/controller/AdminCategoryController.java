package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Category;
import com.blog.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/category")
public class AdminCategoryController {

    private final CategoryService categoryService;

    public AdminCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("categories", categories);
        return "admin/category-list";
    }

    @GetMapping("/list")
    @ResponseBody
    public Result<List<Category>> apiList() {
        List<Category> categories = categoryService.getAllCategories();
        return Result.success(categories);
    }

    @PostMapping("/add")
    @ResponseBody
    public Result<Void> addCategory(@RequestBody Category category) {
        boolean success = categoryService.addCategory(category);
        if (success) {
            return Result.success("分类添加成功");
        }
        return Result.error("分类添加失败");
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Void> updateCategory(@RequestBody Category category) {
        boolean success = categoryService.updateCategory(category);
        if (success) {
            return Result.success("分类更新成功");
        }
        return Result.error("分类更新失败");
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> deleteCategory(@PathVariable Long id) {
        boolean success = categoryService.deleteCategory(id);
        if (success) {
            return Result.success("分类删除成功");
        }
        return Result.error("分类删除失败");
    }
}
