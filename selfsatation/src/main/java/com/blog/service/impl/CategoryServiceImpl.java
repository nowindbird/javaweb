package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Category;
import com.blog.mapper.CategoryMapper;
import com.blog.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Override
    public List<Category> getAllCategories() {
        return baseMapper.selectList(new LambdaQueryWrapper<Category>()
                .orderByAsc(Category::getSort));
    }

    @Override
    public Category getCategoryById(Long id) {
        return baseMapper.selectById(id);
    }

    @Override
    public Category getCategoryBySlug(String slug) {
        return baseMapper.selectOne(new LambdaQueryWrapper<Category>()
                .eq(Category::getSlug, slug));
    }

    @Override
    public boolean addCategory(Category category) {
        return baseMapper.insert(category) > 0;
    }

    @Override
    public boolean updateCategory(Category category) {
        return baseMapper.updateById(category) > 0;
    }

    @Override
    public boolean deleteCategory(Long id) {
        return baseMapper.deleteById(id) > 0;
    }
}
