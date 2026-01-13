package com.example.Question_Service.service;



import com.example.Question_Service.DTO.QuestionWrapper;
import com.example.Question_Service.DTO.Response;
import com.example.Question_Service.entity.Questions;
import com.example.Question_Service.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    public QuestionRepository questionRepository;


    public ResponseEntity<List<Questions> >  getAllQuestions(){
        try{
            return  new ResponseEntity<>(questionRepository.findAll(), HttpStatus.OK);
        }catch (Exception e){
            System.out.println(e);
        }

        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Questions>> getQuestionByCategory(String category) {

        try{
            return new ResponseEntity<>(questionRepository.getQuestionsByCategory(category),HttpStatus.OK);
        }catch (Exception e){
            System.out.println(e);
        }

        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }
//Java cannot infer the generic type for ResponseEntity<> when you pass null.
    public ResponseEntity<Questions> addQuestions(Questions questions) {
        try{
            return new ResponseEntity<>(questionRepository.save(questions),HttpStatus.OK);
        }catch (Exception e){
            System.out.println(e);
        }
      return ResponseEntity.badRequest().build();
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numberOfQuestions) {
        List<Integer> questions=questionRepository.getQuestionsByCategory(category,numberOfQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionById(List<Integer> questionsIds) {
        List<QuestionWrapper> questionWrappers=new ArrayList<>();
        List<Questions> questions=new ArrayList<>();

        for(Integer id: questionsIds){
            questions.add(questionRepository.findById(id).get());
        }
        for(Questions questions1: questions){
            QuestionWrapper questionWrapper=new QuestionWrapper();
            questionWrapper.setId(questions1.getId());
            questionWrapper.setQuestionTitle(questions1.getQuestionTitle());
            questionWrapper.setOption1(questions1.getOption1());
            questionWrapper.setOption2(questions1.getOption2());
            questionWrapper.setOption4(questions1.getOption4());
            questionWrapper.setOption3(questions1.getOption3());
            questionWrappers.add(questionWrapper);
        }
        return new  ResponseEntity<>(questionWrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> response) {

        int right=0;

        for(Response response1: response){
            Questions questions=questionRepository.findById(response1.getId()).get();
            if(response1.getResponse().equals(questions.getRightAnswer())){
                right++;
            }

        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
