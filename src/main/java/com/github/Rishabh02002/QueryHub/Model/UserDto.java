package com.github.Rishabh02002.QueryHub.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
private Long id;
private String password;
private boolean isFaculty;
}
