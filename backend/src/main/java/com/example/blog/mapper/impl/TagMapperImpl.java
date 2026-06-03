package com.example.blog.mapper.impl;

import com.example.blog.domain.dtos.TagDto;
import com.example.blog.domain.entity.Post;
import com.example.blog.domain.entity.PostStatus;
import com.example.blog.domain.entity.Tag;
import com.example.blog.mapper.TagMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public class TagMapperImpl implements TagMapper {
    @Override
    public TagDto toTagDto(Tag tag) {
        return TagDto.builder()
                .id(tag.getId())
                .name(tag.getName())
                .postCount(calculatePostCount(tag.getPosts()))
                .build();
    }


    private Integer calculatePostCount(Collection<Post> posts){
        if(posts == null)
            return 0;
        return (int) posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
