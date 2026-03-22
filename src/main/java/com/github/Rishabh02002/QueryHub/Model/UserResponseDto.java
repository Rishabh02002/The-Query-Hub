package com.github.Rishabh02002.QueryHub.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
   private long id;
    private String name;
    private Boolean isFaculty;
    private long followerCount; // New field
    private long followingCount; // New field
    private Boolean isFirstLogin;
}
