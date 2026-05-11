package com.labmentix.reddit.service;

import com.labmentix.reddit.dto.request.CommentRequest;
import com.labmentix.reddit.dto.response.CommentResponse;
import com.labmentix.reddit.entity.Comment;
import com.labmentix.reddit.entity.Post;
import com.labmentix.reddit.entity.User;
import com.labmentix.reddit.exception.ResourceNotFoundException;
import com.labmentix.reddit.repository.CommentRepository;
import com.labmentix.reddit.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final AuthService authService;

    public CommentResponse addComment(CommentRequest request) {
        User currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + request.getPostId()));

        Comment comment = Comment.builder()
                .content(request.getContent())
                .author(currentUser)
                .post(post)
                .build();

        return mapToResponse(commentRepository.save(comment));
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> getCommentsByPost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new ResourceNotFoundException("Post not found: " + postId);
        }
        return commentRepository.findByPostIdOrderByCreatedAtDesc(postId)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // â”€â”€ Mapper â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€

    private CommentResponse mapToResponse(Comment c) {
        return CommentResponse.builder()
                .id(c.getId())
                .content(c.getContent())
                .authorUsername(c.getAuthor().getUsername())
                .postId(c.getPost().getId())
                .createdAt(c.getCreatedAt())
                .build();
    }
}
