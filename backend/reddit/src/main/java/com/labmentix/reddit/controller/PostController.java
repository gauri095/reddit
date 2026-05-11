package com.labmentix.reddit.controller;

import com.labmentix.reddit.dto.ApiResponse;
import com.labmentix.reddit.dto.request.PostRequest;
import com.labmentix.reddit.dto.response.CommentResponse;
import com.labmentix.reddit.dto.response.PostResponse;
import com.labmentix.reddit.service.CommentService;
import com.labmentix.reddit.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final CommentService commentService;

    // POST /api/posts
    @PostMapping
    public ResponseEntity<ApiResponse<PostResponse>> createPost(
            @Valid @RequestBody PostRequest request) {
        PostResponse response = postService.createPost(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Post created successfully", response));
    }

    // GET /api/posts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PostResponse>> getPost(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Post fetched", postService.getPostById(id)));
    }

    // GET /api/posts?sort=latest|popular
    @GetMapping
    public ResponseEntity<ApiResponse<List<PostResponse>>> getAllPosts(
            @RequestParam(defaultValue = "latest") String sort) {
        List<PostResponse> posts = "popular".equalsIgnoreCase(sort)
                ? postService.getAllPostsSortedByPopularity()
                : postService.getAllPostsSortedByLatest();
        return ResponseEntity.ok(ApiResponse.success("Posts fetched", posts));
    }

    // GET /api/posts/{id}/comments
    @GetMapping("/{id}/comments")
    public ResponseEntity<ApiResponse<List<CommentResponse>>> getComments(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Comments fetched", commentService.getCommentsByPost(id)));
    }
}
