package com.blog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.entity.Comment;

import java.util.List;

public interface CommentService {

    Page<Comment> getCommentPage(int pageNum, int pageSize, Long articleId, Integer status);

    List<Comment> getCommentsByArticleId(Long articleId);

    boolean addComment(Comment comment);

    boolean auditComment(Long id, Integer status);

    boolean deleteComment(Long id);

    int getCommentCountByArticleId(Long articleId);
}
