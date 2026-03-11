package com.github.Rishabh02002.QueryHub.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.UserDto;
import com.github.Rishabh02002.QueryHub.Model.UserLoginDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public UserResponseDto saveUser(UserDto userDto) {
        User user = User.builder().id(userDto.getId()).password(userDto.getPassword()).isFaculty(userDto.isFaculty())
                .build();
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserResponseDto.class);
    }

    public Optional<UserResponseDto> getUser(UserLoginDto userLoginDto) {
        return userRepository.findByIdAndPassword(userLoginDto.getId(), userLoginDto.getPassword())
                .map(user -> modelMapper.map(user, UserResponseDto.class));
    }

}