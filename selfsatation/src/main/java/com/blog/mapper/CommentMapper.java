package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {

    Page<Comment> selectCommentPage(Page<Comment> page, 
                                    @Param("articleId") Long articleId,
                                    @Param("status") Integer status);

    List<Comment> selectByArticleId(@Param("articleId") Long articleId);
}
