package com.github.Rishabh02002.QueryHub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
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
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Data
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private final AdminService adminService;
    @Autowired
    private final UserService userService;


    @PostMapping("/registerAdmin")
    public ResponseEntity<?> registerAdmin(@RequestBody AdminDto adminDto){
        AdminResponseDto adminDto1= adminService.saveAdmin(adminDto);
        if(adminDto1!=null){
            return ResponseEntity.ok(adminDto1);
        }else{
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/loginAdmin")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginDto loginDto ,HttpSession session){
        
        return adminService.getAdmin(loginDto).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }
    @PostMapping("/regitserUser")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody UserDto userDto,HttpSession session) {
        UserResponseDto user = userService.saveUser(userDto);

        if (user!= null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

}
