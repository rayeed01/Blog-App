package com.example.blog.domain;

import com.example.blog.domain.entity.PostStatus;
import lombok.Builder;

import java.util.Set;
import java.util.UUID;

@Builder
public record UpdatePostRequest(UUID id, String title, String content, UUID categoryId, Set<UUID> tagIds, PostStatus status) {
}
