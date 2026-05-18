package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Comment;
import com.blog.mapper.CommentMapper;
import com.blog.service.CommentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Override
    public Page<Comment> getCommentPage(int pageNum, int pageSize, Long articleId, Integer status) {
        Page<Comment> page = new Page<>(pageNum, pageSize);
        Page<Comment> commentPage = baseMapper.selectCommentPage(page, articleId, status);
        return commentPage;
    }

    @Override
    public List<Comment> getCommentsByArticleId(Long articleId) {
        List<Comment> comments = baseMapper.selectByArticleId(articleId);
        buildCommentTree(comments);
        return comments.stream()
                .filter(c -> c.getParentId() == null)
                .collect(Collectors.toList());
    }

    private void buildCommentTree(List<Comment> comments) {
        Map<Long, List<Comment>> groupMap = comments.stream()
                .collect(Collectors.groupingBy(c -> c.getParentId() != null ? c.getParentId() : 0L));
        comments.forEach(c -> {
            if (c.getParentId() != null) {
                List<Comment> children = groupMap.getOrDefault(c.getId(), new ArrayList<>());
                c.setChildren(children);
            }
        });
    }

    @Override
    public boolean addComment(Comment comment) {
        return baseMapper.insert(comment) > 0;
    }

    @Override
    public boolean auditComment(Long id, Integer status) {
        Comment comment = Comment.builder().id(id).status(status).build();
        return baseMapper.updateById(comment) > 0;
    }

    @Override
    @Transactional
    public boolean deleteComment(Long id) {
        baseMapper.delete(new LambdaQueryWrapper<Comment>().eq(Comment::getParentId, id));
        return baseMapper.deleteById(id) > 0;
    }

    @Override
    public int getCommentCountByArticleId(Long articleId) {
        return Math.toIntExact(baseMapper.selectCount(new LambdaQueryWrapper<Comment>()
                .eq(Comment::getArticleId, articleId)
                .eq(Comment::getStatus, 1)));
    }
}
