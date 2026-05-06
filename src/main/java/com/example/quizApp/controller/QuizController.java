package com.example.quizApp.controller;

import com.example.quizApp.entity.QuestionWrapper;
import com.example.quizApp.entity.Quiz;
import com.example.quizApp.entity.ResponseObject;
import com.example.quizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
@Autowired
private QuizService quizService;

@PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,
                                             @RequestParam int numQ, @RequestParam String title){
        return quizService.createQuiz(category,numQ,title);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id){
    List<QuestionWrapper> q=quizService.getQuiz(id);
    if(q.isEmpty())return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);
     return new ResponseEntity<>(q, HttpStatus.FOUND);
    }
    @PostMapping("/submit/{id}")
    public ResponseEntity<?> sendAnswer(@PathVariable Integer id, @RequestBody List<ResponseObject>responses){
    return quizService.calculateAnswer(id,responses);
    }
}
