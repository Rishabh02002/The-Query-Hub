package com.github.Rishabh02002.QueryHub.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionResponseDto;
import com.github.Rishabh02002.QueryHub.entities.Questions;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.FollowRepository;
import com.github.Rishabh02002.QueryHub.repository.LikeRepository;
import com.github.Rishabh02002.QueryHub.repository.QuestionRepository;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class QuestionService {

        private final QuestionRepository questionRepository;
        private final UserRepository userRepository;
        private final LikeRepository likeRepository;
        private final ModelMapper modelMapper;
        private final FollowRepository followRepository;

        @Transactional
        public QuestionResponseDto saveQuestion(QuestionDto dto) {
                User user = userRepository.findById(dto.getUserId())
                                .orElseThrow(() -> new RuntimeException("User not found"));

                Questions question = Questions.builder()
                                .question(dto.getQuestion())
                                .user(user)
                                .build();

                Questions saved = questionRepository.save(question);
                return modelMapper.map(saved, QuestionResponseDto.class);
        }

        public List<QuestionResponseDto> getAllQuestions() {
                return questionRepository.findAll().stream()
                                .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                                .collect(Collectors.toList());
        }

        public List<QuestionResponseDto> getFollowerPrioritizedFeed(Long currentUserId) {
               List<Long> followedIds = followRepository.findByFollowerId(currentUserId)
                                .stream()
                                .map(follow -> follow.getFollowing().getId())
                                .collect(Collectors.toList());

              
                List<Questions> allQuestions = questionRepository.findAllByOrderByCreatedAtDesc();

                
                return allQuestions.stream()
                                .sorted((q1, q2) -> {
                                        boolean q1Followed = followedIds.contains(q1.getUser().getId());
                                        boolean q2Followed = followedIds.contains(q2.getUser().getId());

                                        if (q1Followed && !q2Followed)
                                                return -1; 
                                        if (!q1Followed && q2Followed)
                                                return 1; 
                                        return 0; 
                                })
                                .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                                .collect(Collectors.toList());
        }

        
        public QuestionResponseDto getQuestionDetail(Long id, Long viewerId) {
                Questions ques = questionRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Question not found"));

                QuestionResponseDto dto = modelMapper.map(ques, QuestionResponseDto.class);
                dto.setAuthorName(ques.getUser().getName());

                List<AnswerDto> answerDtos = ques.getAnswers().stream().map(ans -> {

                        return AnswerDto.builder()
                                        .answerId(ans.getAnswerId())
                                        .answer(ans.getAnswer())
                                        .isFaculty(ans.getUser().getIsFaculty())
                                        .authorId(ans.getUser().getId())
                                        .likeCount(likeRepository.countLikesByAnswerId(ans.getAnswerId()))
                                        .isLiked((viewerId != null) &&
                                                        likeRepository.existsByAnswer_AnswerIdAndUser_Id(
                                                                        ans.getAnswerId(), viewerId))
                                        .build();
                }).collect(Collectors.toList());

                dto.setAnswers(answerDtos);
                return dto;
        }

        public List<QuestionResponseDto> getQuestionByInstitute(String institute) {
                return questionRepository.findByAuthorInstitute(institute).stream()
                                .map(ques -> modelMapper.map(ques, QuestionResponseDto.class))
                                .collect(Collectors.toList());
        }

        public String deleteQuestion(Long questionId) {
                questionRepository.deleteById(questionId);
                return "question wih" + questionId + " deleted successfully";
        }
}
