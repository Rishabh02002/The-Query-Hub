package com.github.Rishabh02002.QueryHub.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// this is login dto for admin
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {
    private String instituteId;
    private String password;
}
