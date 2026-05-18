package com.blog.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("article_tag")
public class ArticleTag {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long articleId;

    private Long tagId;

    public ArticleTag() {
    }

    public ArticleTag(Long id, Long articleId, Long tagId) {
        this.id = id;
        this.articleId = articleId;
        this.tagId = tagId;
    }

    public static ArticleTagBuilder builder() {
        return new ArticleTagBuilder();
    }

    public static class ArticleTagBuilder {
        private Long id;
        private Long articleId;
        private Long tagId;

        public ArticleTagBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ArticleTagBuilder articleId(Long articleId) {
            this.articleId = articleId;
            return this;
        }

        public ArticleTagBuilder tagId(Long tagId) {
            this.tagId = tagId;
            return this;
        }

        public ArticleTag build() {
            return new ArticleTag(id, articleId, tagId);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }
}
