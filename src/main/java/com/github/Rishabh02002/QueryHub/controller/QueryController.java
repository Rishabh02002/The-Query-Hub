package com.github.Rishabh02002.QueryHub.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.Rishabh02002.QueryHub.Model.AnswerDto;
import com.github.Rishabh02002.QueryHub.Model.AnswerRequestDto;
import com.github.Rishabh02002.QueryHub.Model.LikeRequestDto;
import com.github.Rishabh02002.QueryHub.Model.LikeResponseDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionDto;
import com.github.Rishabh02002.QueryHub.Model.QuestionResponseDto;
import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.service.AnswersService;
import com.github.Rishabh02002.QueryHub.service.LikeService;
import com.github.Rishabh02002.QueryHub.service.QuestionService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/query")
public class QueryController {

    private final QuestionService questionService;
    private final AnswersService answerService;
    private final LikeService likeService;

    @GetMapping("/showQuestion/{questionId}")
    public ResponseEntity<?> queryDetails(@PathVariable("questionId") Long questionId, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Please login first");
        }

        QuestionResponseDto questionDetail = questionService.getQuestionDetail(questionId, currentUser.getId());
        return questionDetail != null ? ResponseEntity.ok(questionDetail) : ResponseEntity.notFound().build();
    }

    
    @PostMapping("/postQuestion")
    public ResponseEntity<?> postQuestion(@RequestBody QuestionDto questionRequestDto, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        
        questionRequestDto.setUserId(currentUser.getId());

        QuestionResponseDto savedQuestion = questionService.saveQuestion(questionRequestDto);
        return savedQuestion != null ? ResponseEntity.status(HttpStatus.CREATED).body(savedQuestion)
                : ResponseEntity.internalServerError().build();
    }

    
    @PostMapping("/postAnswer")
    public ResponseEntity<?> postAnswer(@RequestBody AnswerRequestDto answerRequestDto, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        // if (currentUser == null) {
        //     return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        // }

        answerRequestDto.setUserId(currentUser.getId());

        AnswerDto savedAnswer = answerService.saveAnswer(answerRequestDto);
        return savedAnswer != null ? ResponseEntity.status(HttpStatus.CREATED).build()
                : ResponseEntity.internalServerError().build();
    }

    
    @PostMapping("/like")
    public ResponseEntity<?> toggleLike(@RequestBody LikeRequestDto likeRequestDto, HttpSession session) {
        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        likeRequestDto.setUserId(currentUser.getId());
        LikeResponseDto response = likeService.toggleLike(likeRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<QuestionResponseDto>> getQuestions(
            @RequestParam(name = "viewerId") Long viewerId,
            @RequestParam(name = "institute", required = false) String institute, HttpSession session) {

        UserResponseDto currentUser = (UserResponseDto) session.getAttribute("currentUser");

        if (currentUser == null) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        if (institute != null && !institute.isEmpty()) {
            List<QuestionResponseDto> instituteFeed = questionService.getQuestionByInstitute(institute);
            return ResponseEntity.ok(instituteFeed);
        }

        List<QuestionResponseDto> prioritizedFeed = questionService.getFollowerPrioritizedFeed(viewerId);

        return ResponseEntity.ok(prioritizedFeed);
    }

    @DeleteMapping("/deleteQuestion/{questionId}")
    public ResponseEntity<?> deleteQuestion(@PathVariable Long questionId) {
        return ResponseEntity.ok().body(questionService.deleteQuestion(questionId));
    }

    @DeleteMapping("/deleteAnswer/{answerId}")
    public ResponseEntity<?> deleteAnswer(@PathVariable Long answerId) {
        return ResponseEntity.ok().body(answerService.deleteAnswer(answerId));
    }
}