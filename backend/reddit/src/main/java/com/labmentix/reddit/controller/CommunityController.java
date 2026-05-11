package com.labmentix.reddit.controller;

import com.labmentix.reddit.dto.ApiResponse;
import com.labmentix.reddit.dto.request.CommunityRequest;
import com.labmentix.reddit.dto.response.CommunityResponse;
import com.labmentix.reddit.dto.response.PostResponse;
import com.labmentix.reddit.service.CommunityService;
import com.labmentix.reddit.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communities")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;
    private final PostService postService;

    // POST /api/communities
    @PostMapping
    public ResponseEntity<ApiResponse<CommunityResponse>> createCommunity(
            @Valid @RequestBody CommunityRequest request) {
        CommunityResponse response = communityService.createCommunity(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Community created successfully", response));
    }

    // GET /api/communities
    @GetMapping
    public ResponseEntity<ApiResponse<List<CommunityResponse>>> getAllCommunities() {
        return ResponseEntity.ok(
                ApiResponse.success("Communities fetched", communityService.getAllCommunities()));
    }

    // GET /api/communities/{slug}
    @GetMapping("/{slug}")
    public ResponseEntity<ApiResponse<CommunityResponse>> getCommunity(
            @PathVariable String slug) {
        return ResponseEntity.ok(
                ApiResponse.success("Community fetched", communityService.getCommunityBySlug(slug)));
    }

    // GET /api/communities/{slug}/posts
    @GetMapping("/{slug}/posts")
    public ResponseEntity<ApiResponse<List<PostResponse>>> getPostsByCommunity(
            @PathVariable String slug) {
        return ResponseEntity.ok(
                ApiResponse.success("Posts fetched", postService.getPostsByCommunity(slug)));
    }
}
