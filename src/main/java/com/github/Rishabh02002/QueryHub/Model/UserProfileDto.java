package com.github.Rishabh02002.QueryHub.Model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileDto {
    private Long id;
    private String name;
    private String instituteName;
    private Boolean isFaculty;
    private Long totalLikes;
    private long followerCount; // New
    private long followingCount; // New
    private List<UserResponseDto> followingList;
    private List<UserResponseDto> followerList;
    private List<QuestionResponseDto> questions;
    private List<AnswerDto> answers;

}
