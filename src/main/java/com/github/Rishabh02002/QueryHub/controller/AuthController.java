package com.github.Rishabh02002.QueryHub.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.Rishabh02002.QueryHub.Model.UserLoginDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.service.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Data
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDto userLoginDto, HttpSession session) {
        Optional<UserResponseDto> userDto = userService.getUser(userLoginDto);
        if (!userDto.isEmpty()) {
            session.setAttribute("currentUser", userDto.get());
        }
        return userDto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

    }

    
}
