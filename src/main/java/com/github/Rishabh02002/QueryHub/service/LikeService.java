package com.github.Rishabh02002.QueryHub.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.LikeRequestDto;
import com.github.Rishabh02002.QueryHub.Model.LikeResponseDto;
import com.github.Rishabh02002.QueryHub.entities.Answers;
import com.github.Rishabh02002.QueryHub.entities.Likes;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.AnswerRepository;
import com.github.Rishabh02002.QueryHub.repository.LikeRepository;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class LikeService {
    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final AnswerRepository answerRepository;

    
    @Transactional
    public LikeResponseDto toggleLike(LikeRequestDto dto) {
        Optional<Likes> existingLike = likeRepository.findByAnswer_AnswerIdAndUser_Id(
                dto.getAnswerId(), dto.getUserId());

        boolean isNowLiked;

        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            isNowLiked = false;
        } else {
            
            Answers answer = answerRepository.findById(dto.getAnswerId())
                    .orElseThrow(() -> new RuntimeException("Answer not found"));
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Likes newLike = Likes.builder()
                    .answer(answer)
                    .user(user)
                    .build();

            likeRepository.save(newLike);
            isNowLiked = true;
        }

      
        long newCount = likeRepository.countLikesByAnswerId(dto.getAnswerId());

        return LikeResponseDto.builder()
                .answerId(dto.getAnswerId())
                .totalLikes(newCount)
                .isLiked(isNowLiked)
                .build();
    }


    public boolean isLikedByUser(Long answerId, Long userId) {
        return likeRepository.existsByAnswer_AnswerIdAndUser_Id(answerId, userId);
    }
}
