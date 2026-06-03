package com.example.blog.mapper;

import com.example.blog.domain.dtos.PostDto;
import com.example.blog.domain.entity.Post;

public interface PostMapper {
    PostDto toDto(Post post);
}
