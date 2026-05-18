package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.ArticleTag;
import com.blog.entity.Tag;
import com.blog.mapper.ArticleTagMapper;
import com.blog.mapper.TagMapper;
import com.blog.service.TagService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {

    private final ArticleTagMapper articleTagMapper;

    public TagServiceImpl(ArticleTagMapper articleTagMapper) {
        this.articleTagMapper = articleTagMapper;
    }

    @Override
    public List<Tag> getAllTags() {
        return baseMapper.selectList(new LambdaQueryWrapper<Tag>()
                .orderByDesc(Tag::getId));
    }

    @Override
    public Tag getTagById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    public Tag getTagBySlug(String slug) {
        return baseMapper.selectOne(new LambdaQueryWrapper<Tag>()
                .eq(Tag::getSlug, slug));
    }

    @Override
    public boolean addTag(Tag tag) {
        return baseMapper.insert(tag) > 0;
    }

    @Override
    public boolean updateTag(Tag tag) {
        return baseMapper.updateById(tag) > 0;
    }

    @Override
    public boolean deleteTag(Long id) {
        articleTagMapper.delete(new LambdaQueryWrapper<ArticleTag>()
                .eq(ArticleTag::getTagId, id));
        return baseMapper.deleteById(id) > 0;
    }

    @Override
    public List<Tag> getTagsByArticleId(Long articleId) {
        List<ArticleTag> articleTags = articleTagMapper.selectList(
                new LambdaQueryWrapper<ArticleTag>().eq(ArticleTag::getArticleId, articleId));
        if (articleTags.isEmpty()) {
            return List.of();
        }
        List<Long> tagIds = articleTags.stream()
                .map(ArticleTag::getTagId)
                .toList();
        return baseMapper.selectList(new LambdaQueryWrapper<Tag>()
                .in(Tag::getId, tagIds));
    }
}
