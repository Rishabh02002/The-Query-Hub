package com.github.Rishabh02002.QueryHub.Model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LikeResponseDto {
    private Long answerId;
    private long totalLikes;
    private Boolean isLiked; 
}
