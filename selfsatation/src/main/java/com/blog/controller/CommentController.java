package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Comment;
import com.blog.service.CommentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/add")
    public Result<Void> addComment(@RequestBody Comment comment, HttpServletRequest request) {
        comment.setIp(request.getRemoteAddr());
        comment.setUserAgent(request.getHeader("User-Agent"));
        comment.setStatus(0);
        
        if (comment.getParentId() != null && comment.getParentId() == 0) {
            comment.setParentId(null);
        }
        
        boolean success = commentService.addComment(comment);
        if (success) {
            return Result.success("评论提交成功，等待审核");
        }
        return Result.error("评论提交失败");
    }

    @GetMapping("/list/{articleId}")
    public Result<?> getComments(@PathVariable Long articleId) {
        return Result.success(commentService.getCommentsByArticleId(articleId));
    }
}
