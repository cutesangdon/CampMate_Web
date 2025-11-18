package com.Campmate.DYCampmate.service;

import com.Campmate.DYCampmate.dto.CommentPostRequestDTO;
import com.Campmate.DYCampmate.dto.CommentResponseDTO;
import com.Campmate.DYCampmate.dto.CommunityDetailResponseDTO;
import com.Campmate.DYCampmate.dto.CommunityPostRequestDTO;
import com.Campmate.DYCampmate.dto.CommunitySummaryResponseDTO;
import com.Campmate.DYCampmate.entity.CommentEntity;
import com.Campmate.DYCampmate.entity.CommunityEntity;
import com.Campmate.DYCampmate.entity.CustomerEntity;
import com.Campmate.DYCampmate.repository.CommentRepo;
import com.Campmate.DYCampmate.repository.CommunityRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final CommunityRepo communityRepository;
    private final CommentRepo commentRepository;

    // 1. 모든 게시글 조회 (최신순)
    @Transactional(readOnly = true)
    public List<CommunitySummaryResponseDTO> getAllPosts() {
        return communityRepository.findAllByOrderByIdDesc().stream()
                .map(CommunitySummaryResponseDTO::new) // ✅ [수정] DTO 이름 변경
                .collect(Collectors.toList());
    }

    // 2. 특정 게시글 상세 조회 (댓글 포함)
    @Transactional(readOnly = true)
    public CommunityDetailResponseDTO getPostById(Long postId) {
        CommunityEntity post = communityRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다: " + postId));
        return new CommunityDetailResponseDTO(post); //
    }

    // 3. 새 게시글 작성
    @Transactional
    public CommunityEntity createPost(CommunityPostRequestDTO dto, CustomerEntity author) {
        CommunityEntity newPost = CommunityEntity.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .author(author)
                .build();
        return communityRepository.save(newPost);
    }

    // 4. 새 댓글 작성
    @Transactional
    public CommentResponseDTO createComment(CommentPostRequestDTO dto, Long postId, CustomerEntity author) { // ✅ [수정] DTO 이름 변경
        CommunityEntity post = communityRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다: " + postId));

        CommentEntity newComment = CommentEntity.builder()
                .comment(dto.getComment()) // ✅ @Getter가 추가되어 정상 작동
                .author(author)
                .community(post)
                .build();

        CommentEntity savedComment = commentRepository.save(newComment);
        return new CommentResponseDTO(savedComment); // ✅ [수정] DTO 이름 변경
    }
}