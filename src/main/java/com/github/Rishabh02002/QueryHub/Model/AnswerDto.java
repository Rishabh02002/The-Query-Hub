package com.github.Rishabh02002.QueryHub.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
// this is Answer response dto
public class AnswerDto {
    private Long answerId;
    private String answer;
    private String authorName;
    private long authorId;
    private long likeCount;
    private Boolean isFaculty;
    private Boolean isLiked;

}
