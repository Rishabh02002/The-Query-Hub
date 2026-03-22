package com.github.Rishabh02002.QueryHub.Model;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponseDto {
    private Long questionId;
    private String question;
    private String authorName;
    private Long authorId;
    private String instituteName;
    private LocalDateTime createdAt;
    private List<AnswerDto> answers; // Includes like counts
}

