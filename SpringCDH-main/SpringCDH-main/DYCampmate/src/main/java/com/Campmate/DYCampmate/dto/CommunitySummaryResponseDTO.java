package com.Campmate.DYCampmate.dto;

import com.Campmate.DYCampmate.entity.CommunityEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class CommunitySummaryResponseDTO {
    private Long id;
    private String title;
    private String authorNickname;
    private LocalDateTime createdDate;
    private int commentCount;

    public CommunitySummaryResponseDTO(CommunityEntity entity) {
        this.id = entity.getId();
        this.title = entity.getTitle();
        this.authorNickname = (entity.getAuthor() != null) ? entity.getAuthor().getNickname() : "알 수 없음";
        this.createdDate = entity.getCreatedDate();
        this.commentCount = (entity.getComments() != null) ? entity.getComments().size() : 0;
    }
}