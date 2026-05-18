CREATE DATABASE IF NOT EXISTS blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE blog;

CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `email` VARCHAR(100),
    `nickname` VARCHAR(50),
    `avatar` VARCHAR(255),
    `role` VARCHAR(20) DEFAULT 'USER',
    `status` TINYINT DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL UNIQUE,
    `slug` VARCHAR(50) NOT NULL UNIQUE,
    `description` VARCHAR(255),
    `sort` INT DEFAULT 0,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `tag` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL UNIQUE,
    `slug` VARCHAR(50) NOT NULL UNIQUE,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `article` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `slug` VARCHAR(200) NOT NULL UNIQUE,
    `content` LONGTEXT NOT NULL,
    `summary` VARCHAR(500),
    `cover_image` VARCHAR(255),
    `category_id` BIGINT,
    `read_time` INT DEFAULT 5,
    `view_count` BIGINT DEFAULT 0,
    `status` TINYINT DEFAULT 0,
    `comment_status` TINYINT DEFAULT 1,
    `recommend` TINYINT DEFAULT 0,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0,
    FOREIGN KEY (`category_id`) REFERENCES `category`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `article_tag` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `article_id` BIGINT NOT NULL,
    `tag_id` BIGINT NOT NULL,
    FOREIGN KEY (`article_id`) REFERENCES `article`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`tag_id`) REFERENCES `tag`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `comment` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `article_id` BIGINT NOT NULL,
    `user_id` BIGINT,
    `nickname` VARCHAR(50) NOT NULL,
    `email` VARCHAR(100),
    `content` TEXT NOT NULL,
    `avatar` VARCHAR(255),
    `parent_id` BIGINT DEFAULT NULL,
    `reply_to_id` BIGINT DEFAULT NULL,
    `status` TINYINT DEFAULT 0,
    `ip` VARCHAR(50),
    `user_agent` VARCHAR(255),
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0,
    FOREIGN KEY (`article_id`) REFERENCES `article`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`parent_id`) REFERENCES `comment`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `sys_config` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `config_key` VARCHAR(100) NOT NULL UNIQUE,
    `config_value` TEXT,
    `description` VARCHAR(255),
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` TINYINT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `user` (`username`, `password`, `email`, `nickname`, `role`, `status`) VALUES
('admin', '$2a$10$GQJkKXaZ7w8vQ9uR6tS7eT8fU9iV0jW1kX2lY3mZ4nA5bB6cC7dD8eE9fF0g', 'admin@example.com', '管理员', 'ADMIN', 1);

INSERT INTO `category` (`name`, `slug`, `description`, `sort`) VALUES
('技术分享', 'tech', '技术文章分享', 1),
('生活随笔', 'life', '生活感悟与随笔', 2),
('读书笔记', 'reading', '读书心得与笔记', 3),
('项目实战', 'project', '项目实战经验', 4);

INSERT INTO `tag` (`name`, `slug`) VALUES
('Java', 'java'),
('Spring Boot', 'spring-boot'),
('MySQL', 'mysql'),
('Redis', 'redis'),
('前端', 'frontend'),
('Vue', 'vue'),
('React', 'react'),
('Go', 'go');

INSERT INTO `article` (`title`, `slug`, `content`, `summary`, `category_id`, `read_time`, `status`, `comment_status`, `recommend`) VALUES
('Spring Boot 3.0 新特性详解', 'spring-boot-3-features', '# Spring Boot 3.0 新特性详解\n\nSpring Boot 3.0 是一个重大版本更新，带来了许多令人兴奋的新特性。\n\n## 1. Java 17 基线\n\nSpring Boot 3.0 要求至少 Java 17，这意味着我们可以使用所有 Java 17 的新特性。\n\n```java\npublic class Example {\n    public void varExample() {\n        var list = List.of(\"a\", \"b\", \"c\");\n        list.forEach(System.out::println);\n    }\n}\n```\n\n## 2. 虚拟线程支持\n\nJava 21 引入的虚拟线程在 Spring Boot 3.2+ 中得到了更好的支持。\n\n## 3. Jakarta EE 10\n\n从 javax 迁移到 jakarta 命名空间。\n\n## 总结\n\nSpring Boot 3.0 是一个值得升级的版本，带来了许多性能和功能上的改进。', '本文详细介绍了 Spring Boot 3.0 的主要新特性，包括 Java 17 基线、虚拟线程支持、Jakarta EE 10 迁移等内容。', 1, 8, 1, 1, 1),
('MySQL 8.0 性能优化指南', 'mysql-8-performance', '# MySQL 8.0 性能优化指南\n\nMySQL 8.0 带来了许多性能改进和新功能。\n\n## 索引优化\n\n合理使用索引是提升查询性能的关键。\n\n```sql\nCREATE INDEX idx_user_email ON user(email);\n```\n\n## 查询优化\n\n使用 EXPLAIN 分析查询计划。\n\n## InnoDB 引擎\n\nInnoDB 是 MySQL 8.0 的默认存储引擎，提供了更好的并发性能。', '本文介绍了 MySQL 8.0 的性能优化技巧，包括索引优化、查询优化和 InnoDB 引擎特性。', 1, 6, 1, 1, 1),
('我的技术成长之路', 'tech-growth', '# 我的技术成长之路\n\n回顾我的技术学习历程。\n\n## 入门阶段\n\n从 Hello World 开始，一步步走进编程的世界。\n\n## 进阶之路\n\n不断学习新技术，积累项目经验。\n\n## 未来展望\n\n保持学习的热情，持续进步。', '分享我的技术成长经历和学习心得。', 2, 5, 1, 1, 0);

INSERT INTO `article_tag` (`article_id`, `tag_id`) VALUES
(1, 1),
(1, 2),
(2, 3),
(3, 1);

INSERT INTO `sys_config` (`config_key`, `config_value`, `description`) VALUES
('site_title', '个人技术博客', '网站标题'),
('site_description', '分享技术，记录成长', '网站描述'),
('site_keywords', 'Java,Spring Boot,技术博客', '网站关键词'),
('author_name', '技术博主', '作者名称'),
('author_email', 'blog@example.com', '作者邮箱'),
('github_url', 'https://github.com', 'GitHub地址'),
('weibo_url', '', '微博地址'),
('about_content', '这是一个个人技术博客，分享技术文章和生活感悟。', '关于页面内容');
