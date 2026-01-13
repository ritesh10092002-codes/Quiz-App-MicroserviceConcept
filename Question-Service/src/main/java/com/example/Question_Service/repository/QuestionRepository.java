package com.example.Question_Service.repository;


import com.example.Question_Service.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Questions,Integer> {
//    Questions getByCategory(String category);
//Spring Data JPA Method Name Query Derivation.
    List<Questions> getQuestionsByCategory(String category);

    @Query(value = "SELECT q.id FROM questions q where q.category=:category ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
    List<Integer> getQuestionsByCategory(String category, int numQ);
}
