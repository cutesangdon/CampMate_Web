package com.Campmate.DYCampmate.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommunityPostRequestDTO {
    private String title;
    private String content;
}