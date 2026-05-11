package com.labmentix.reddit.service;

import com.labmentix.reddit.dto.request.VoteRequest;
import com.labmentix.reddit.entity.Post;
import com.labmentix.reddit.entity.User;
import com.labmentix.reddit.entity.Vote;
import com.labmentix.reddit.entity.VoteType;
import com.labmentix.reddit.exception.ResourceNotFoundException;
import com.labmentix.reddit.repository.PostRepository;
import com.labmentix.reddit.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class VoteService {

    private final VoteRepository voteRepository;
    private final PostRepository postRepository;
    private final AuthService authService;

    public void vote(VoteRequest request) {
        User currentUser = authService.getCurrentUser();
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + request.getPostId()));

        Optional<Vote> existingVote = voteRepository.findByUserAndPost(currentUser, post);

        if (existingVote.isPresent()) {
            Vote vote = existingVote.get();

            if (vote.getType() == request.getVoteType()) {
                // Same vote type â†’ toggle off (remove the vote)
                voteRepository.delete(vote);
                int delta = request.getVoteType() == VoteType.UPVOTE ? -1 : 1;
                post.setVoteCount(post.getVoteCount() + delta);

            } else {
                // Different vote type â†’ flip direction (+2 or -2)
                vote.setType(request.getVoteType());
                voteRepository.save(vote);
                int delta = request.getVoteType() == VoteType.UPVOTE ? 2 : -2;
                post.setVoteCount(post.getVoteCount() + delta);
            }

        } else {
            // New vote
            Vote vote = Vote.builder()
                    .type(request.getVoteType())
                    .user(currentUser)
                    .post(post)
                    .build();
            voteRepository.save(vote);
            int delta = request.getVoteType() == VoteType.UPVOTE ? 1 : -1;
            post.setVoteCount(post.getVoteCount() + delta);
        }

        postRepository.save(post);
    }
}
