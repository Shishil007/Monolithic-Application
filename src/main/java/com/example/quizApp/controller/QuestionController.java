    package com.example.quizApp.controller;

    import com.example.quizApp.entity.Question;
    import com.example.quizApp.service.QuestionService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/question")
    public class QuestionController {
        @Autowired
        private QuestionService questionService;

        @GetMapping("/allQuestion")
        public List<Question> getAllQuestion() {
            return questionService.getAllQ();
            //        return "Hi, initial testing";
        }

        @GetMapping("/category/{category}")
        public List<Question> getAllQbyCategory(@PathVariable String category) {
            return questionService.getAllQbyCategory(category);
        }

        @PostMapping("/add")
        public ResponseEntity<?> createEntry(@RequestBody Question question) {
            return new ResponseEntity<>(questionService.createEntry(question), HttpStatus.CREATED);
        }

        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateEntry(@PathVariable Integer id,@RequestBody Question q) {
            boolean flag = questionService.updateEntry(id,q);
            if (!flag) {
                return new ResponseEntity<>("Updating failed, the reason can be anything", HttpStatus.EXPECTATION_FAILED);
            }
            return new ResponseEntity<>(q, HttpStatus.OK);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<?> deleteEntry(@PathVariable Integer id){
            boolean flag=questionService.deleteEntry(id);
            if(!flag){
                return new ResponseEntity<>("Unable to delete user, reason could be anything", HttpStatus.EXPECTATION_FAILED);
            }
            return new ResponseEntity<>("Successfully deleted User with the given Id", HttpStatus.OK);
        }

    }
