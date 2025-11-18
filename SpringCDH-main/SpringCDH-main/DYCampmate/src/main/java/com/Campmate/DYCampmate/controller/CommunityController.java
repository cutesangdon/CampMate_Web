package com.Campmate.DYCampmate.controller;

import com.Campmate.DYCampmate.dto.CommentPostRequestDTO;
import com.Campmate.DYCampmate.dto.CommentResponseDTO;
import com.Campmate.DYCampmate.dto.CommunityDetailResponseDTO;
import com.Campmate.DYCampmate.dto.CommunityPostRequestDTO;
import com.Campmate.DYCampmate.dto.CommunitySummaryResponseDTO;
import com.Campmate.DYCampmate.entity.CustomerEntity;
import com.Campmate.DYCampmate.repository.CustomerRepo;
import com.Campmate.DYCampmate.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/community")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;
    private final CustomerRepo customerRepository;

    // 1. 모든 게시글 목록 조회
    @GetMapping
    public ResponseEntity<List<CommunitySummaryResponseDTO>> getAllPosts() { // ✅ [수정] DTO 이름 변경
        return ResponseEntity.ok(communityService.getAllPosts());
    }

    // 2. 특정 게시글 상세 조회
    @GetMapping("/{postId}")
    public ResponseEntity<CommunityDetailResponseDTO> getPostById(@PathVariable Long postId) { // ✅ [수정] DTO 이름 변경
        return ResponseEntity.ok(communityService.getPostById(postId));
    }

    // 3. 새 게시글 작성
    @PostMapping
    public ResponseEntity<Void> createPost(@RequestBody CommunityPostRequestDTO dto, Authentication authentication) { // ✅ [수정] DTO 이름 변경
        String customerIdStr = authentication.getName();
        CustomerEntity author = customerRepository.findByCustomerId(customerIdStr)
                .orElseThrow(() -> new IllegalArgumentException("인증된 사용자를 찾을 수 없습니다."));

        communityService.createPost(dto, author);
        return ResponseEntity.ok().build();
    }

    // 4. 새 댓글 작성
    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommentResponseDTO> createComment(@PathVariable Long postId,
                                                            @RequestBody CommentPostRequestDTO dto, // ✅ [수정] DTO 이름 변경
                                                            Authentication authentication) {
        String customerIdStr = authentication.getName();
        CustomerEntity author = customerRepository.findByCustomerId(customerIdStr)
                .orElseThrow(() -> new IllegalArgumentException("인증된 사용자를 찾을 수 없습니다."));

        CommentResponseDTO newComment = communityService.createComment(dto, postId, author); // ✅ [수정] DTO 이름 변경
        return ResponseEntity.ok(newComment);
    }
}