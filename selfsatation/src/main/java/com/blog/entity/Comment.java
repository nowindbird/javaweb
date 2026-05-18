package com.blog.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@TableName("comment")
public class Comment {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long articleId;

    private Long userId;

    private String nickname;

    private String email;

    private String content;

    private String avatar;

    private Long parentId;

    private Long replyToId;

    private Integer status;

    private String ip;

    private String userAgent;

    @TableLogic
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @TableField(exist = false)
    private String replyToName;

    @TableField(exist = false)
    private User user;

    @TableField(exist = false)
    private List<Comment> children;

    public Comment() {
    }

    public Comment(Long id, Long articleId, Long userId, String nickname, String email, String content,
                   String avatar, Long parentId, Long replyToId, Integer status, String ip, String userAgent,
                   Integer deleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.articleId = articleId;
        this.userId = userId;
        this.nickname = nickname;
        this.email = email;
        this.content = content;
        this.avatar = avatar;
        this.parentId = parentId;
        this.replyToId = replyToId;
        this.status = status;
        this.ip = ip;
        this.userAgent = userAgent;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static CommentBuilder builder() {
        return new CommentBuilder();
    }

    public static class CommentBuilder {
        private Long id;
        private Long articleId;
        private Long userId;
        private String nickname;
        private String email;
        private String content;
        private String avatar;
        private Long parentId;
        private Long replyToId;
        private Integer status;
        private String ip;
        private String userAgent;
        private Integer deleted;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public CommentBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CommentBuilder articleId(Long articleId) {
            this.articleId = articleId;
            return this;
        }

        public CommentBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public CommentBuilder nickname(String nickname) {
            this.nickname = nickname;
            return this;
        }

        public CommentBuilder email(String email) {
            this.email = email;
            return this;
        }

        public CommentBuilder content(String content) {
            this.content = content;
            return this;
        }

        public CommentBuilder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }

        public CommentBuilder parentId(Long parentId) {
            this.parentId = parentId;
            return this;
        }

        public CommentBuilder replyToId(Long replyToId) {
            this.replyToId = replyToId;
            return this;
        }

        public CommentBuilder status(Integer status) {
            this.status = status;
            return this;
        }

        public CommentBuilder ip(String ip) {
            this.ip = ip;
            return this;
        }

        public CommentBuilder userAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        public CommentBuilder deleted(Integer deleted) {
            this.deleted = deleted;
            return this;
        }

        public CommentBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public CommentBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Comment build() {
            return new Comment(id, articleId, userId, nickname, email, content, avatar, parentId,
                              replyToId, status, ip, userAgent, deleted, createdAt, updatedAt);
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getReplyToId() {
        return replyToId;
    }

    public void setReplyToId(Long replyToId) {
        this.replyToId = replyToId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public Integer getDeleted() {
        return deleted;
    }

    public void setDeleted(Integer deleted) {
        this.deleted = deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getReplyToName() {
        return replyToName;
    }

    public void setReplyToName(String replyToName) {
        this.replyToName = replyToName;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Comment> getChildren() {
        return children;
    }

    public void setChildren(List<Comment> children) {
        this.children = children;
    }
}
