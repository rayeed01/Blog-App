package com.example.blog.controllers;

import com.example.blog.domain.dtos.PostDto;
import com.example.blog.domain.entity.Post;
import com.example.blog.mapper.PostMapper;
import com.example.blog.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;

    @GetMapping
    public ResponseEntity<Set<PostDto>> getAllPost(@RequestParam(required = false)UUID categoryId,
                                                    @RequestParam(required = false)UUID tagId){
        List<Post> posts = postService.getAllPost(categoryId, tagId);
        Set<PostDto> postDtos = posts.stream().map(postMapper::toDto).collect(Collectors.toSet());
        return ResponseEntity.ok(postDtos);

    }
}
