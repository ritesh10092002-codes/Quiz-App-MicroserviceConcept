package com.example.Question_Service.controller;


import com.example.Question_Service.DTO.QuestionWrapper;
import com.example.Question_Service.DTO.Response;
import com.example.Question_Service.entity.Questions;
import com.example.Question_Service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuestionController {

    @Autowired
    public QuestionService questionService;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions(){
        return questionService.getAllQuestions();

    }

    @GetMapping("/questions/{category}")
    public ResponseEntity<List<Questions>> getQuestionByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("/questions")
    public ResponseEntity<Questions> addQuestions(@RequestBody Questions questions){
        return questionService.addQuestions(questions);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String category,@RequestParam Integer numberOfQuestions)
    {
        return questionService.getQuestionsForQuiz(category,numberOfQuestions);
     }

     @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@RequestBody List<Integer> questionsIds){
        return questionService.getQuestionById(questionsIds);
     }
     @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
        return questionService.getScore(response);
     }
}
