package com.labmentix.reddit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.labmentix.reddit.entity.Post;
import com.labmentix.reddit.entity.User;
import com.labmentix.reddit.entity.Vote;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    Optional<Vote> findByUserAndPost(User user, Post post);
}
