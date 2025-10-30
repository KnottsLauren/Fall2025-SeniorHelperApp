package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.QuizDto;
import edu.fscj.cop3024c.seniorhelper.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;

@RestController
@RequestMapping("/api/modules/{moduleId}/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;
    @Autowired
    private AuthService authService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    /* ----- Quiz Endpoints ----- */

    // 1. Create a new quiz.
    @PostMapping
    public ResponseEntity<QuizDto> create(@PathVariable Long moduleId,
                                          @RequestBody QuizDto quizDto) {
        QuizDto created = quizService.createQuiz(moduleId, quizDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    // 2. Retrieve an existing quiz.
    @GetMapping
    public ResponseEntity<QuizDto> getQuiz(@PathVariable Long moduleId) {
        QuizDto quiz = quizService.findQuiz(moduleId);
        return ResponseEntity.ok(quiz);
    }
    // 3. Update an existing quiz.
    @PutMapping
    public ResponseEntity<QuizDto> update(@PathVariable Long moduleId,
                                          @RequestBody QuizDto quizDto) {
        QuizDto updated = quizService.updateQuiz(moduleId, quizDto);
        return ResponseEntity.ok(updated);
    }
    // 4. Delete a quiz.
    @DeleteMapping
    public ResponseEntity<QuizDto> delete(@PathVariable Long moduleId) {
        quizService.deleteQuiz(moduleId);
        return ResponseEntity.noContent().build();
    }
}