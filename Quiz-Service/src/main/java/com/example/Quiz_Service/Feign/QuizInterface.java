package com.example.Quiz_Service.Feign;


import com.example.Quiz_Service.DTO.QuestionWrapper;
import com.example.Quiz_Service.DTO.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "QUESTION-SERVICE")
public interface QuizInterface {
    @GetMapping("/api/generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String category, @RequestParam Integer numberOfQuestions);


    @PostMapping("/api/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@RequestBody List<Integer> questionsIds);

    @PostMapping("/api/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response);
}
