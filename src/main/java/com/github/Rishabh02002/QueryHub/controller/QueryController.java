package com.github.Rishabh02002.QueryHub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionDto;
import com.github.Rishabh02002.QueryHub.service.AnswersService;
import com.github.Rishabh02002.QueryHub.service.QuestionService;

import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Data
@RequestMapping("/query")
public class QueryController {
    @Autowired
    private final QuestionService questionService;

    @Autowired
    private final AnswersService answerService;

    @RequestMapping("/showQuestion/{questionId}")
    public ResponseEntity<?> QueryDetails(@PathVariable("questionId") Long questionId, HttpSession session) {
        if (session.getAttribute("currentUser") == null) {
            return ResponseEntity.internalServerError().build();
        }
        return questionService.getQuestionByid(questionId).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
        // we can also send some string in response for showing error in front end
    }

    @PostMapping("/postQuestion")
    public ResponseEntity<?> postQuestion(@RequestParam("question") String question, HttpSession session) {
        if (session.getAttribute("currentUser") == null) {
            return ResponseEntity.internalServerError().build();
        }
        QuestionDto questionDto = QuestionDto.builder().question(question).build();
        QuestionDto qDto = questionService.saveQuestion(questionDto);
        if (qDto != null) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/postAnswer")
    public ResponseEntity<?> postAnswers(@RequestParam("answer") String answer,
            @RequestParam("questionId") Long questionId, HttpSession session)

    {
        if (session.getAttribute("currentUser") == null) {
            return ResponseEntity.internalServerError().build();
        }
        AnswerDto answerDto = AnswerDto.builder().answer(answer).build();
        if (answerService.saveAnswer(answerDto, questionId).getAnswer() == null) {
            return ResponseEntity.ok().build();
        }
        else{
            return ResponseEntity.internalServerError().build();
        }

    }

}
