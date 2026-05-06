package com.example.quizApp.service;

import com.example.quizApp.dao.QuestionDao;
import com.example.quizApp.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionDao questionDao;

    public List<Question> getAllQ(){
        List<Question>l=questionDao.findAll();
        return l;

    }
    public List<Question> getAllQbyCategory(String category){
        return questionDao.findByCategory(category);
    }
    public Question createEntry(Question question){

        return questionDao.save(question);
    }
    public boolean updateEntry(Integer id, Question question){
        if (!questionDao.existsById(id)) {
            return false; // record not found
        }
        question.setId(id);   // attach the id from URL
        questionDao.save(question); // Hibernate sees id → UPDATE
        return true;

    }
    public boolean deleteEntry(Integer id){
        Optional<Question>q=questionDao.findById(id);
        if(q.isEmpty())return false;
        questionDao.deleteById(id);
        return true;
    }

}
