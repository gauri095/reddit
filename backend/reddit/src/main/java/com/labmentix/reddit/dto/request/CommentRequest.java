package com.labmentix.reddit.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CommentRequest {

    @NotBlank(message = "Content is required")
    @Size(min = 1, max = 2000, message = "Comment must be 1-2000 characters")
    private String content;

    @NotNull(message = "Post ID is required")
    private Long postId;
}
