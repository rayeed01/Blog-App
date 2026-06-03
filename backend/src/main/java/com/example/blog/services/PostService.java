package com.example.blog.services;

import com.example.blog.domain.entity.Post;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPost(UUID categoryId, UUID tagId);
}
