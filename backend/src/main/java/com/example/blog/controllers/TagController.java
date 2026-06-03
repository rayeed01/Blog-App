package com.example.blog.controllers;

import com.example.blog.domain.dtos.CreateTagsRequest;
import com.example.blog.domain.dtos.TagDto;
import com.example.blog.domain.entity.Tag;
import com.example.blog.mapper.TagMapper;
import com.example.blog.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagDto>> getAllTags(){
        List<Tag> tags = tagService.getTags();
        var tagResponses = tags.stream()
                .map(tagMapper::toTagDto)
                .toList();
        return ResponseEntity.ok(tagResponses);
    }

    @PostMapping
    public ResponseEntity<List<TagDto>> createTag(@RequestBody CreateTagsRequest createTagsRequest){
        List<Tag> savedTags = tagService.createTags(createTagsRequest.names());
        List<TagDto> createdTagDto = savedTags.stream().map(tagMapper::toTagDto).toList();
        return new ResponseEntity<>(createdTagDto,HttpStatus.CREATED);
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable UUID id){
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}
