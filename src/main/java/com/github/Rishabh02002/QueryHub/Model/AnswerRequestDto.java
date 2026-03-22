package com.github.Rishabh02002.QueryHub.Model;

import lombok.Data;

@Data
public class AnswerRequestDto {
    private String answer;
    private Long questionId;
    private Long userId;
}
