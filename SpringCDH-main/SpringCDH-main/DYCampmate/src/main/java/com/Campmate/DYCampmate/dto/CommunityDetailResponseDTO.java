package com.Campmate.DYCampmate.dto;

import com.Campmate.DYCampmate.entity.CommunityEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@NoArgsConstructor
public class CommunityDetailResponseDTO {
    private Long id;
    private String title;
    private String content;
    private String authorNickname;
    private LocalDateTime createdDate;
    private List<CommentResponseDTO> comments;

    public CommunityDetailResponseDTO(CommunityEntity entity) {
        this.id = entity.getId();
        this.title = entity.getTitle();
        this.content = entity.getContent();
        this.authorNickname = (entity.getAuthor() != null) ? entity.getAuthor().getNickname() : "알 수 없음";
        this.createdDate = entity.getCreatedDate();
        this.comments = entity.getComments().stream()
                .map(CommentResponseDTO::new)
                .collect(Collectors.toList());
    }
}