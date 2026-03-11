package com.github.Rishabh02002.QueryHub.Model;

import java.util.List;

import com.github.Rishabh02002.QueryHub.entities.Answers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionDto {
    private String question;
     private List<Answers> answers;
}
