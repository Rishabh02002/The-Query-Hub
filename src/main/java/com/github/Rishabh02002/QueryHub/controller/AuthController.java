package com.github.Rishabh02002.QueryHub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.Rishabh02002.QueryHub.Model.UserLoginDto;
import com.github.Rishabh02002.QueryHub.Model.UserProfileDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.service.FollowService;
import com.github.Rishabh02002.QueryHub.service.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.RequiredArgsConstructor;
//this is user controller
@RestController
@RequiredArgsConstructor
@Data
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final FollowService followService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDto loginDto, HttpSession session) {
        return userService.login(loginDto)
                .<ResponseEntity<?>>map(userResponse -> {
                    session.setAttribute("currentUser", userResponse);
                    return ResponseEntity.ok(userResponse);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid ID or Password"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate(); // Clear the session
        return ResponseEntity.ok().build();
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<UserProfileDto> getUserProfile(@PathVariable Long userId) {

        UserProfileDto profile = userService.getUserProfile(userId);
        return ResponseEntity.ok(profile);
    }

    @PostMapping("/follow/{followingId}")
    public ResponseEntity<String> followUser(@PathVariable Long followingId, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        // if (currentUser == null)
        //     return ResponseEntity.status(401).build();

        String message = followService.toggleFollow(currentUser.getId(), followingId);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/is-following/{followingId}")
    public ResponseEntity<Boolean> isFollowing(@PathVariable Long followingId, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        // if (currentUser == null)
        //     return ResponseEntity.ok(false);

        return ResponseEntity.ok(followService.doesFollow(currentUser.getId(), followingId));
    }

    @GetMapping("/suggestions/{userId}")
    public ResponseEntity<List<UserResponseDto>> getWhoToFollow(@PathVariable Long userId) {
        try {
            List<UserResponseDto> suggestions = userService.getWhoToFollow(userId);
            return ResponseEntity.ok(suggestions);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/update-password")
    public ResponseEntity<?> updatePassword(@RequestBody PasswordChangeRequest request) {
        try {
            if (request.getNewPassword() == null || request.getNewPassword().isEmpty()) {
                return ResponseEntity.badRequest().body("New password cannot be empty");
            }

            userService.updatePassword(
                    request.getUserId(),
                    request.getOldPassword(),
                    request.getNewPassword());

            return ResponseEntity.ok("Password updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred");
        }
    }

    @Data
    public static class PasswordChangeRequest {
        private Long userId;
        private String oldPassword;
        private String newPassword;
    }
}
