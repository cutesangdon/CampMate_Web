package com.Campmate.DYCampmate.dto;

import com.Campmate.DYCampmate.entity.CommentEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class CommentResponseDTO {
    private Long id;
    private String comment;
    private String authorNickname;
    private LocalDateTime createdDate;

    public CommentResponseDTO(CommentEntity entity) {
        this.id = entity.getId();
        this.comment = entity.getComment();
        this.authorNickname = (entity.getAuthor() != null) ? entity.getAuthor().getNickname() : "알 수 없음";
        this.createdDate = entity.getCreatedDate();
    }
}