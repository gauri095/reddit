package com.labmentix.reddit.controller;

import com.labmentix.reddit.dto.ApiResponse;
import com.labmentix.reddit.dto.request.VoteRequest;
import com.labmentix.reddit.service.VoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/votes")
@RequiredArgsConstructor
public class VoteController {

    private final VoteService voteService;

    // POST /api/votes
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> vote(@Valid @RequestBody VoteRequest request) {
        voteService.vote(request);
        return ResponseEntity.ok(ApiResponse.success("Vote recorded", null));
    }
}
