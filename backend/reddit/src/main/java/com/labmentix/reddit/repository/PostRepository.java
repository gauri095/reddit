package com.labmentix.reddit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.labmentix.reddit.entity.Post;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByCommunitySlugOrderByCreatedAtDesc(String slug);
    List<Post> findAllByOrderByCreatedAtDesc();
    List<Post> findAllByOrderByVoteCountDesc();
}
