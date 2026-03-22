package com.github.Rishabh02002.QueryHub.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.Model.AnswerRequestDto;
import com.github.Rishabh02002.QueryHub.entities.Answers;
import com.github.Rishabh02002.QueryHub.entities.Questions;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.AnswerRepository;
import com.github.Rishabh02002.QueryHub.repository.LikeRepository;
import com.github.Rishabh02002.QueryHub.repository.QuestionRepository;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class AnswersService {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final ModelMapper modelMapper;

   
    @Transactional
    public AnswerDto saveAnswer(AnswerRequestDto dto) {
        Questions question = questionRepository.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        User author = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Answers answerEntity = Answers.builder()
                .answer(dto.getAnswer())
                .question(question)
                .user(author) // This now works!
                .build();

        Answers saved = answerRepository.save(answerEntity);

        return AnswerDto.builder()
                .answerId(saved.getAnswerId())
                .answer(saved.getAnswer())
                .authorName(author.getName()) 
                .likeCount(0)
                .isLiked(false)
                .build();
    }

   
    public List<AnswerDto> findAnswersByQuestion(Long questionId, Long viewerId) {
        List<Answers> entries = answerRepository.findAnswersByQuestionId(questionId);

        return entries.stream().map(entity -> {
            long count = likeRepository.countLikesByAnswerId(entity.getAnswerId());
            boolean liked = (viewerId != null) &&
                    likeRepository.existsByAnswer_AnswerIdAndUser_Id(entity.getAnswerId(), viewerId);

            return AnswerDto.builder()
                    .answerId(entity.getAnswerId())
                    .answer(entity.getAnswer())
                    .authorName(entity.getUser().getName())
                    .likeCount(count)
                    .isLiked(liked)
                    .build();
        }).collect(Collectors.toList());
    }

    public List<AnswerDto> getAnswersByUser(Long userId) {
         List<Answers> answers = answerRepository.findByUserId(userId);

        return answers.stream().map(ans -> {
            AnswerDto dto = new AnswerDto();
            dto.setAnswerId(ans.getAnswerId());
            dto.setAnswer(ans.getAnswer());
            dto.setLikeCount(likeRepository.countLikesByAnswerId(ans.getAnswerId()));
            
            dto.setIsFaculty(ans.getUser().getIsFaculty());
            return dto;
        }).collect(Collectors.toList());
    }

    public String deleteAnswer(Long answerId) {
        answerRepository.deleteById(answerId);
        return "answer with" + answerId + "deleted successfully";
    }
}
