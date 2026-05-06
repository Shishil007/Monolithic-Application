package com.example.quizApp.service;

import com.example.quizApp.dao.QuestionDao;
import com.example.quizApp.dao.QuizDao;
import com.example.quizApp.entity.Question;
import com.example.quizApp.entity.QuestionWrapper;
import com.example.quizApp.entity.Quiz;
import com.example.quizApp.entity.ResponseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuizDao quizDao;
    @Autowired
    private QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title){
        List<Question> questionList= questionDao.findRandomQuestionsByCategory(category,numQ);
        Quiz q=new Quiz();
        q.setTitle(title);
        q.setQuestions(questionList);
        quizDao.save(q);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }
    public List<QuestionWrapper> getQuiz(Integer id){
        Optional<Quiz> q=quizDao.findById(id);
        if(!q.isPresent())return null;
        List<Question>questionsFromDB=q.get().getQuestions();
        List<QuestionWrapper>questionsForUser=new ArrayList<>();

        for(Question Q:questionsFromDB){
        QuestionWrapper qr=new QuestionWrapper(Q.getId(),Q.getQuestionTitle(),Q.getOption1(),Q.getOption2(),Q.getOption3(),Q.getOption4());
        questionsForUser.add(qr);
        }
        return questionsForUser;

    }
    public ResponseEntity<Integer> calculateAnswer(Integer id, List<ResponseObject>responses){
        Quiz quiz=quizDao.findById(id).get();
        int right=0;
        int i=0;
        List<Question>questions=quiz.getQuestions();
        for(ResponseObject res:responses){
            if(res.getResponses().equals(questions.get(i).rightAnswer))right++;
            i++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }

}
