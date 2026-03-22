package com.github.Rishabh02002.QueryHub.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionResponseDto;
import com.github.Rishabh02002.QueryHub.Model.UserDto;
import com.github.Rishabh02002.QueryHub.Model.UserLoginDto;
import com.github.Rishabh02002.QueryHub.Model.UserProfileDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.entities.Answers;
import com.github.Rishabh02002.QueryHub.entities.Questions;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.AdminRepository;
import com.github.Rishabh02002.QueryHub.repository.AnswerRepository;
import com.github.Rishabh02002.QueryHub.repository.FollowRepository;
import com.github.Rishabh02002.QueryHub.repository.QuestionRepository;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final FollowRepository followRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public UserResponseDto saveUser(UserDto userDto, String loggedInAdminId) {
        User user = modelMapper.map(userDto, User.class);
        
        user.setAdmin(adminRepository.findByInstituteId(loggedInAdminId).get());
        User saved = userRepository.save(user);
        user.setIsFirstLogin(true); 
        return modelMapper.map(saved, UserResponseDto.class);
    }

    @Transactional
    public void updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        
        if (!user.getPassword().equals(oldPassword)) {
            throw new RuntimeException("Current password incorrect");
        }

        user.setPassword(newPassword);
        user.setIsFirstLogin(false);
        userRepository.save(user);
    }

    public Optional<UserResponseDto> login(UserLoginDto loginDto) {
        return userRepository.findByIdAndPassword(loginDto.getId(), loginDto.getPassword())
                .map(user -> modelMapper.map(user, UserResponseDto.class));
    }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
        return modelMapper.map(user, UserResponseDto.class);
    }

    public UserProfileDto getUserProfile(Long userId) {
   
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    
    long followerCount = followRepository.countByFollowingId(userId);
    long followingCount = followRepository.countByFollowerId(userId);

    
    List<Questions> userQuestions = questionRepository.findByUserId(userId);
    List<Answers> userAnswers = answerRepository.findByUserId(userId);
    Long totalLikes = Optional.ofNullable(answerRepository.countTotalLikesByUserId(userId)).orElse(0L);

    
    List<QuestionResponseDto> qDtos = userQuestions.stream()
            .map(q -> modelMapper.map(q, QuestionResponseDto.class))
            .collect(Collectors.toList());

    List<AnswerDto> aDtos = userAnswers.stream()
            .map(a -> modelMapper.map(a, AnswerDto.class))
            .collect(Collectors.toList());

    
    List<UserResponseDto> userResponseDtos = followRepository.findFollowedUserDtosByUserId(userId);
    List<UserResponseDto> userResponseDtos2=followRepository.findFollowerUserDtosByUserId(userId);

   
    return new UserProfileDto(
            user.getId(),
            user.getName(),
            (user.getAdmin() != null) ? user.getAdmin().getName() : "Independent Node",
            Boolean.TRUE.equals(user.getIsFaculty()),
            totalLikes,
            followerCount,
            followingCount,
            userResponseDtos,
            userResponseDtos2,
            qDtos,
            aDtos
    );
}
    public List<UserResponseDto> getAllUsersByAdmin(Long adminId) {
        List<User> users = userRepository.findByAdminIdOrderByIdAsc(adminId);

        if (users == null || users.isEmpty()) {
            throw new RuntimeException("No users registered by you");
        }

        return users.stream().map(userEntity -> {
            UserResponseDto dto = new UserResponseDto();
            dto.setId(userEntity.getId());
            dto.setName(userEntity.getName());
            
            dto.setIsFaculty(Boolean.TRUE.equals(userEntity.getIsFaculty()));
            return dto;
        }).collect(Collectors.toList());
    }

    public void updateUser(Long id, UserDto userDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceAccessException("User not found"));

        existingUser.setName(userDto.getName());

      
        existingUser.setIsFaculty(Boolean.TRUE.equals(userDto.getIsFaculty()));

        if (userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            existingUser.setPassword(userDto.getPassword());
        }
        userRepository.save(existingUser);
    }

    
    public String deleteUserById(Long userId, Long adminId) {
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

        if (!user.getAdmin().getId().equals(adminId)) {
            throw new RuntimeException("Unauthorized: You do not have permission to delete this user.");
        }

        
        userRepository.delete(user);

        return "User " + userId + " has been successfully deleted.";
    }

    public List<UserResponseDto> getWhoToFollow(Long currentUserId) {
        
        List<User> suggestions = userRepository.findSuggestedFaculty(currentUserId, PageRequest.of(0, 5));

        return suggestions.stream()
                .map(user -> {
                    UserResponseDto dto = modelMapper.map(user, UserResponseDto.class);
                    dto.setFollowerCount(followRepository.countByFollowingId(user.getId()));
                    return dto;
                })
                .collect(Collectors.toList());
    }
}