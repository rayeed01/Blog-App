package com.example.blog.mapper.impl;

import com.example.blog.domain.dtos.CreateCategoryRequest;
import com.example.blog.domain.entity.PostStatus;
import com.example.blog.domain.dtos.CategoryDto;
import com.example.blog.domain.entity.Category;
import com.example.blog.domain.entity.Post;
import com.example.blog.mapper.CategoryMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapperImpl implements CategoryMapper {
    @Override
    public CategoryDto toDto(Category category) {
        return CategoryDto.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .postCount(calculatePostCount(category.getPosts()))
                        .build();
    }

    @Override
    public Category toEntity(CreateCategoryRequest createCategoryRequest) {
        return Category.builder()
                .name(createCategoryRequest.name())
                .build();
    }

    private long calculatePostCount(List<Post> posts){
        if(posts == null)
            return 0;
        return posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
