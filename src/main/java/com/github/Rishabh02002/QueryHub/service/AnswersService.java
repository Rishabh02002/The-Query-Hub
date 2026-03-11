package com.github.Rishabh02002.QueryHub.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.entities.Answers;
import com.github.Rishabh02002.QueryHub.entities.Questions;
import com.github.Rishabh02002.QueryHub.repository.AnswerRepository;
import com.github.Rishabh02002.QueryHub.repository.QuestionRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class AnswersService {
    @Autowired
    private final AnswerRepository answerRepository;
    private final ModelMapper modelMapper;
    private final QuestionRepository questionRepository;

    @Transactional
    public AnswerDto saveAnswer(AnswerDto answerDto, Long questionId) {
        Optional<Questions> optional = questionRepository.findById(questionId);

        Answers answers = Answers.builder().answer(answerDto.getAnswer())
                .question(optional.get()).build();
        Answers returnedAsnwer=answerRepository.save(answers);
        return AnswerDto.builder().answer(returnedAsnwer.getAnswer()).build();

    }

    public List<AnswerDto> findAnswersByQuestion(int questionId) {

        List<Answers> entries = answerRepository.findAnswersByQuestionId(questionId);
        return entries.stream().map(entity -> {
            AnswerDto answerDto = new AnswerDto();
            answerDto.setAnswer(entity.getAnswer());
            return answerDto;
        }).collect(Collectors.toList());
    }

}
