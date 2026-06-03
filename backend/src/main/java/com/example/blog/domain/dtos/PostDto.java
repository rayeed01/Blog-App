package com.example.blog.domain.dtos;

import com.example.blog.domain.entity.PostStatus;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Builder
public record PostDto (UUID id,
                       String title,
                       String content,
                       CategoryDto category,
                       AuthorDto author,
                       Set<TagDto> tags,
                       int readingTime,
                       LocalDateTime createdAt,
                       LocalDateTime updatedAt,
                       PostStatus status){
}
