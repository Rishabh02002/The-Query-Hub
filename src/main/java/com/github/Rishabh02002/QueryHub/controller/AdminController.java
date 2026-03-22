package com.github.Rishabh02002.QueryHub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.Rishabh02002.QueryHub.Model.AdminDto;
import com.github.Rishabh02002.QueryHub.Model.AdminResponseDto;
import com.github.Rishabh02002.QueryHub.Model.LoginDto;
import com.github.Rishabh02002.QueryHub.Model.UserDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.service.AdminService;
import com.github.Rishabh02002.QueryHub.service.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final UserService userService;

    
    @PostMapping("/registerAdmin")
    public ResponseEntity<AdminResponseDto> registerAdmin(@RequestBody AdminDto adminDto) {
        AdminResponseDto savedAdmin = adminService.saveAdmin(adminDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAdmin);
    }

   
    @PostMapping("/loginAdmin")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginDto loginDto, HttpSession session) {
        return adminService.login(loginDto)
                .map(adminResponseDto -> {
                    session.setAttribute("currentAdmin", adminResponseDto);
                    return ResponseEntity.ok(adminResponseDto);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

   
    @PostMapping("/registerUser")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserDto userDto, HttpSession session) {
       
        AdminResponseDto admin = (AdminResponseDto) session.getAttribute("currentAdmin");
        UserResponseDto savedUser = userService.saveUser(userDto, admin.getInstituteId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/my-users/{adminId}")
    public ResponseEntity<List<UserResponseDto>> getMyUsers(@PathVariable Long adminId) {
        List<UserResponseDto> users = userService.getAllUsersByAdmin(adminId);

        return ResponseEntity.ok(users);
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        userService.updateUser(id, userDto);

        return ResponseEntity.ok("User updated successfully");
    }

    @DeleteMapping("/delete-user/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId, HttpSession session) {
        
        AdminResponseDto currentAdmin = (AdminResponseDto) session.getAttribute("currentAdmin");

        String message = userService.deleteUserById(userId, currentAdmin.getId());
        return ResponseEntity.ok(message);
    }
}