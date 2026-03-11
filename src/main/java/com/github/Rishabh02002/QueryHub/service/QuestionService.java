package com.github.Rishabh02002.QueryHub.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.QuestionDto;
import com.github.Rishabh02002.QueryHub.entities.Questions;
import com.github.Rishabh02002.QueryHub.repository.QuestionRepository;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class QuestionService {
    @Autowired
    private final QuestionRepository questionRepository;

    private final ModelMapper modelMapper;

    public QuestionDto saveQuestion(QuestionDto questionDto) {
        Questions question = Questions.builder().question(questionDto.getQuestion()).build();
        Questions fetchedQuestion =questionRepository.save(question);
        return modelMapper.map(fetchedQuestion,QuestionDto.class);
    }

    public List<QuestionDto> getAllQuestions() {
        List<Questions> questions = questionRepository.findAll();
        return questions.stream().map(que -> {
            QuestionDto questionDto = new QuestionDto();
            questionDto.setQuestion(que.getQuestion());
            return questionDto;
        }).collect(Collectors.toList());
    }

    public Optional<QuestionDto> getQuestionByid(Long id) {
        return questionRepository.findById(id).map(question -> modelMapper.map(question, QuestionDto.class));

    }
}
