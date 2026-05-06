package com.example.quizApp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "question_title")
    public String questionTitle;

    public String option1;
    public String option2;
    public String option3;
    public String option4;

    @Column(name = "right_answer")
    public String rightAnswer;

    @Column(name = "difficultylevel")
    public String difficultylevel;

    public String category;
}