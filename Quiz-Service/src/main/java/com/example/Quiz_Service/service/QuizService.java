package com.example.Quiz_Service.service;


import com.example.Quiz_Service.DTO.QuestionWrapper;
import com.example.Quiz_Service.DTO.Response;
import com.example.Quiz_Service.Feign.QuizInterface;
import com.example.Quiz_Service.entity.Questions;
import com.example.Quiz_Service.entity.Quiz;
import com.example.Quiz_Service.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {
//
//    @Autowired
//    private QuestionRepository questionRepository;
    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private QuizInterface quizInterface;
    public ResponseEntity<String> createQuizByCategory(String category, int numQ, String title) {
//

        //call generate url-RestTemplate
        //But RestTemplate used with hardcoded url--> prod not allow this
        //use Fiegn  client which is typical way of representing to communicate with another service
        //next we need is service discovery --> discover particular api --> Eureka server
        //All microservices need to register in eureka server --> which is server registry
        //One microservice can search another microservice
        List<Integer> questions=quizInterface.getQuestionForQuiz(category,numQ).getBody();
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsList(questions);
        quizRepository.save(quiz);


        return new ResponseEntity<>("Success", HttpStatus.OK);


    }

    public List<QuestionWrapper> getQuestionsById(Long id) {
//        Quiz quiz=quizRepository.getById(id);
//        List<Questions> questions=quiz.getQuestionsList();
        Quiz quiz=quizRepository.findById(id).get();
        List<Integer> questionsIds=quiz.getQuestionsList();

      List<QuestionWrapper> questions=quizInterface.getQuestions(questionsIds).getBody();



        return  questions;

    }

    public ResponseEntity<Integer> calculateResult(Long id, List<Response>  response) {
   ResponseEntity<Integer> score=  quizInterface.getScore(response);
return score;
    }
}
