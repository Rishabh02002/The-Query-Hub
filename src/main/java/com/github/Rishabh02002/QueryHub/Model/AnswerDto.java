package com.github.Rishabh02002.QueryHub.Model;

import com.github.Rishabh02002.QueryHub.entities.Questions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnswerDto {
    private String answer;
    private Questions question;

}
