package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Tag;
import com.blog.service.TagService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/tag")
public class AdminTagController {

    private final TagService tagService;

    public AdminTagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public String list(Model model) {
        List<Tag> tags = tagService.getAllTags();
        model.addAttribute("tags", tags);
        return "admin/tag-list";
    }

    @GetMapping("/list")
    @ResponseBody
    public Result<List<Tag>> apiList() {
        List<Tag> tags = tagService.getAllTags();
        return Result.success(tags);
    }

    @PostMapping("/add")
    @ResponseBody
    public Result<Void> addTag(@RequestBody Tag tag) {
        boolean success = tagService.addTag(tag);
        if (success) {
            return Result.success("标签添加成功");
        }
        return Result.error("标签添加失败");
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Void> updateTag(@RequestBody Tag tag) {
        boolean success = tagService.updateTag(tag);
        if (success) {
            return Result.success("标签更新成功");
        }
        return Result.error("标签更新失败");
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> deleteTag(@PathVariable Long id) {
        boolean success = tagService.deleteTag(id);
        if (success) {
            return Result.success("标签删除成功");
        }
        return Result.error("标签删除失败");
    }
}
