package com.example.blog.mapper;

import com.example.blog.domain.dtos.TagDto;
import com.example.blog.domain.entity.Tag;

public interface TagMapper {
    TagDto toTagDto(Tag tag);
}
