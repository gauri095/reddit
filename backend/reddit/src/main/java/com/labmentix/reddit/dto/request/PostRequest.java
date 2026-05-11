package com.labmentix.reddit.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PostRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 300, message = "Title must be 3-300 characters")
    private String title;

    private String content;
    private String imageUrl;
    private String url;

    @NotBlank(message = "Community slug is required")
    private String communitySlug;
}
