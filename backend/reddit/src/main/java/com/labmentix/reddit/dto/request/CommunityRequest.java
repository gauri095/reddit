package com.labmentix.reddit.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CommunityRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be 3-50 characters")
    private String name;

    @NotBlank(message = "Slug is required")
    @Size(min = 3, max = 50, message = "Slug must be 3-50 characters")
    @Pattern(regexp = "^[a-z0-9-]+$", message = "Slug must be lowercase with hyphens only")
    private String slug;

    @Size(max = 500, message = "Description must be under 500 characters")
    private String description;
}
