package com.example.Question_Service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "questions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String category;          // Java / Python / SQL

    @Column(name = "difficulty_level", length = 20, nullable = false)
    private String difficultyLevel;   // Easy / Medium / Hard

    @Column(name = "question_title", length = 500, nullable = false)
    private String questionTitle;

    @Column(length = 255, nullable = false)
    private String option1;

    @Column(length = 255, nullable = false)
    private String option2;

    @Column(length = 255, nullable = false)
    private String option3;

    @Column(length = 255, nullable = false)
    private String option4;

    @Column(name = "right_answer", length = 255, nullable = false)
    private String rightAnswer;
}
