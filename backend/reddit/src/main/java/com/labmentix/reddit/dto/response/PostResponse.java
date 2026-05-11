package com.labmentix.reddit.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String imageUrl;
    private String url;
    private int voteCount;
    private int commentCount;
    private String authorUsername;
    private String communitySlug;
    private String communityName;
    private LocalDateTime createdAt;
}
