package com.blog.service;

import com.blog.entity.Tag;

import java.util.List;

public interface TagService {

    List<Tag> getAllTags();

    Tag getTagById(Long id);

    Tag getTagBySlug(String slug);

    boolean addTag(Tag tag);

    boolean updateTag(Tag tag);

    boolean deleteTag(Long id);

    List<Tag> getTagsByArticleId(Long articleId);
}
