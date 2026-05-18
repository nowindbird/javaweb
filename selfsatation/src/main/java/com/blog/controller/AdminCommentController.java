package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Comment;
import com.blog.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/comment")
public class AdminCommentController {

    private final CommentService commentService;

    public AdminCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public String list(Model model,
                       @RequestParam(defaultValue = "1") int page,
                       @RequestParam(defaultValue = "20") int size,
                       @RequestParam(required = false) Integer status) {
        
        List<Comment> comments = commentService.getCommentPage(page, size, null, status).getRecords();
        model.addAttribute("comments", comments);
        model.addAttribute("status", status);
        
        return "admin/comment-list";
    }

    @PostMapping("/audit")
    @ResponseBody
    public Result<Void> auditComment(@RequestParam Long id, @RequestParam Integer status) {
        boolean success = commentService.auditComment(id, status);
        if (success) {
            return Result.success(status == 1 ? "审核通过" : "审核拒绝");
        }
        return Result.error("操作失败");
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public Result<Void> deleteComment(@PathVariable Long id) {
        boolean success = commentService.deleteComment(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
