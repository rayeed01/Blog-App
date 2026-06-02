package com.example.blog.mapper;

import com.example.blog.domain.dtos.CreateCategoryRequest;
import com.example.blog.domain.dtos.CategoryDto;
import com.example.blog.domain.entity.Category;

public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toEntity(CreateCategoryRequest createCategoryRequest);
}
