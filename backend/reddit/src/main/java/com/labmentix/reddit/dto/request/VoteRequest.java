package com.labmentix.reddit.dto.request;

import com.labmentix.reddit.entity.VoteType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequest {

    @NotNull(message = "Post ID is required")
    private Long postId;

    @NotNull(message = "Vote type is required (UPVOTE or DOWNVOTE)")
    private VoteType voteType;
}
