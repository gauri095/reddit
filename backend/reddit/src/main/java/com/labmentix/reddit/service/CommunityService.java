package com.labmentix.reddit.service;

import com.labmentix.reddit.dto.request.CommunityRequest;
import com.labmentix.reddit.dto.response.CommunityResponse;
import com.labmentix.reddit.entity.Community;
import com.labmentix.reddit.entity.User;
import com.labmentix.reddit.exception.AppException;
import com.labmentix.reddit.exception.ResourceNotFoundException;
import com.labmentix.reddit.repository.CommunityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommunityService {

    private final CommunityRepository communityRepository;
    private final AuthService authService;

    public CommunityResponse createCommunity(CommunityRequest request) {
        if (communityRepository.existsBySlug(request.getSlug())) {
            throw new AppException("A community with slug '" + request.getSlug() + "' already exists");
        }
        if (communityRepository.existsByName(request.getName())) {
            throw new AppException("A community named '" + request.getName() + "' already exists");
        }

        User currentUser = authService.getCurrentUser();

        Community community = Community.builder()
                .name(request.getName())
                .slug(request.getSlug().toLowerCase())
                .description(request.getDescription())
                .creator(currentUser)
                .build();

        return mapToResponse(communityRepository.save(community));
    }

    @Transactional(readOnly = true)
    public List<CommunityResponse> getAllCommunities() {
        return communityRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CommunityResponse getCommunityBySlug(String slug) {
        Community community = communityRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Community not found: " + slug));
        return mapToResponse(community);
    }

   
    private CommunityResponse mapToResponse(Community c) {
        return CommunityResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .slug(c.getSlug())
                .description(c.getDescription())
                .createdBy(c.getCreator().getUsername())
                .postCount(c.getPosts().size())
                .createdAt(c.getCreatedAt())
                .build();
    }
}
