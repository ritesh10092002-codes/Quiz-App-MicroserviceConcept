package com.example.Quiz_Service.controller;


import com.example.Quiz_Service.DTO.QuestionWrapper;
import com.example.Quiz_Service.DTO.QuizDTO;
import com.example.Quiz_Service.DTO.Response;
import com.example.Quiz_Service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    public QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO){
      return  quizService.createQuizByCategory(quizDTO.getCategory(),quizDTO.getNumQuestions(),quizDTO.getTitle());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@PathVariable Long id){
       return new ResponseEntity<>(quizService.getQuestionsById(id),HttpStatus.OK);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> calculateResult(@PathVariable Long id,@RequestBody List<Response>  response){
     return quizService.calculateResult(id,response);

    }

}
