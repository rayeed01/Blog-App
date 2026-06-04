package com.example.blog.mapper.impl;

import com.example.blog.domain.CreatePostRequest;
import com.example.blog.domain.UpdatePostRequest;
import com.example.blog.domain.dtos.*;
import com.example.blog.domain.entity.Post;
import com.example.blog.domain.entity.PostStatus;
import com.example.blog.domain.entity.Tag;
import com.example.blog.domain.entity.User;
import com.example.blog.mapper.CategoryMapper;
import com.example.blog.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PostMapperImpl implements PostMapper {

    private final CategoryMapper categoryMapper;

    @Override
    public PostDto toDto(Post post) {
        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .category(categoryMapper.toDto(post.getCategory()))
                .author(mapAuthor(post.getAuthor()))
                .tags(mapTags(post.getTags()))
                .readingTime(post.getReadingTime())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .status(post.getStatus())
                .build();
    }

    @Override
    public CreatePostRequest toCreatePostRequest(CreatePostRequestDto createPostRequestDto) {
        return CreatePostRequest.builder()
                .title(createPostRequestDto.title())
                .content(createPostRequestDto.content())
                .categoryId(createPostRequestDto.categoryId())
                .tagIds(createPostRequestDto.tagIds())
                .status(createPostRequestDto.status())
                .build();
    }

    @Override
    public UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto updatePostRequestDto) {
        return UpdatePostRequest.builder()
                .id(updatePostRequestDto.id())
                .title(updatePostRequestDto.title())
                .content(updatePostRequestDto.content())
                .categoryId(updatePostRequestDto.categoryId())
                .tagIds(updatePostRequestDto.tagIds())
                .status(updatePostRequestDto.status())
                .build();
    }

    private AuthorDto mapAuthor(User author){
        if(author == null)
            return null;
        return AuthorDto.builder()
                .id(author.getId())
                .name(author.getName())
                .build();
    }
    private Set<TagDto> mapTags(Set<Tag> tags){
        if(tags == null)
            return Set.of();
        return tags.stream()
                .map(tag -> TagDto
                        .builder().id(tag.getId())
                        .name(tag.getName())
                        .postCount(calculatePostCount(tag.getPosts()))
                        .build())
                .collect(Collectors.toSet());
    }
    private Integer calculatePostCount(Collection<Post> posts){
        if(posts == null)
            return 0;
        return (int) posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
