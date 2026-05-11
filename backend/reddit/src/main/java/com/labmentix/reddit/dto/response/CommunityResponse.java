package com.labmentix.reddit.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommunityResponse {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private String createdBy;
    private int postCount;
    private LocalDateTime createdAt;
}
