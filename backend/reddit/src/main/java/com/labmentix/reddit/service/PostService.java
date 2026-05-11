package com.labmentix.reddit.service;

import com.labmentix.reddit.dto.request.PostRequest;
import com.labmentix.reddit.dto.response.PostResponse;
import com.labmentix.reddit.entity.Community;
import com.labmentix.reddit.entity.Post;
import com.labmentix.reddit.entity.User;
import com.labmentix.reddit.exception.ResourceNotFoundException;
import com.labmentix.reddit.repository.CommunityRepository;
import com.labmentix.reddit.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PostService {

    private final PostRepository postRepository;
    private final CommunityRepository communityRepository;
    private final AuthService authService;

    public PostResponse createPost(PostRequest request) {
        User currentUser = authService.getCurrentUser();

        Community community = communityRepository.findBySlug(request.getCommunitySlug())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Community not found: " + request.getCommunitySlug()));

        Post post = Post.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .url(request.getUrl())
                .author(currentUser)
                .community(community)
                .build();

        return mapToResponse(postRepository.save(post));
    }

    @Transactional(readOnly = true)
    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + id));
        return mapToResponse(post);
    }

    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByCommunity(String slug) {
        return postRepository.findByCommunitySlugOrderByCreatedAtDesc(slug)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PostResponse> getAllPostsSortedByLatest() {
        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PostResponse> getAllPostsSortedByPopularity() {
        return postRepository.findAllByOrderByVoteCountDesc()
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

  
    private PostResponse mapToResponse(Post p) {
        return PostResponse.builder()
                .id(p.getId())
                .title(p.getTitle())
                .content(p.getContent())
                .imageUrl(p.getImageUrl())
                .url(p.getUrl())
                .voteCount(p.getVoteCount())
                .commentCount(p.getComments().size())
                .authorUsername(p.getAuthor().getUsername())
                .communitySlug(p.getCommunity().getSlug())
                .communityName(p.getCommunity().getName())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
