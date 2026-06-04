package com.example.blog.domain.dtos;

import com.example.blog.domain.entity.PostStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.Set;
import java.util.UUID;

@Builder
public record UpdatePostRequestDto(@NotNull(message = "Post Id is required")
                                   UUID id,

                                   @NotBlank(message = "Title is required")
                                   @Size(min = 3, max = 200, message = "Tittle must be between {min} and {max} characters")
                                   String title,

                                   @NotBlank(message = "Content is required")
                                   @Size(min = 1, max = 50000, message = "Content must be between {min} and {max} characters")
                                   String content,

                                   @NotNull
                                   UUID categoryId,

                                   @Size(max = 10, message = "Max of {max} tags allowed per post")
                                   Set<UUID> tagIds,

                                   @NotNull(message = "Status is required")
                                   PostStatus status) {
}
