package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    Page<Article> selectArticlePage(Page<Article> page, 
                                    @Param("keyword") String keyword,
                                    @Param("categoryId") Long categoryId,
                                    @Param("tagId") Long tagId);

    Article selectArticleDetail(@Param("id") Long id);

    Article selectArticleBySlug(@Param("slug") String slug);

    List<Article> selectArticlesByCategory(@Param("categoryId") Long categoryId);

    List<Article> selectArticlesByTag(@Param("tagId") Long tagId);

    List<Article> selectRecommendArticles(@Param("limit") Integer limit);

    List<Article> selectArchiveArticles();
}
