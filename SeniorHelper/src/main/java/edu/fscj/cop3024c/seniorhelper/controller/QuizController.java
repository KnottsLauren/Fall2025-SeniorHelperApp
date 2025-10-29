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
//@RequestMapping("/api/modules/{moduleId}/lessons/{lessonId}/quizzes")
@RequestMapping("/api/modules/{moduleId}/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;
    @Autowired
    private AuthService authService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // Quiz Endpoints
    @PostMapping
    public ResponseEntity<QuizDto> create(@PathVariable Long moduleId,
                                          @RequestBody QuizDto quizDto) {
        QuizDto created = quizService.createQuiz(moduleId, quizDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<QuizDto> getQuiz(@PathVariable Long moduleId) {
        QuizDto quiz = quizService.findQuiz(moduleId);
        return ResponseEntity.ok(quiz);
    }

    @PutMapping
    public ResponseEntity<QuizDto> update(@PathVariable Long moduleId,
                                          @RequestBody QuizDto quizDto) {
        QuizDto updated = quizService.updateQuiz(moduleId, quizDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping
    public ResponseEntity<QuizDto> delete(@PathVariable Long moduleId) {
        quizService.deleteQuiz(moduleId);
        return ResponseEntity.noContent().build();
    }

//    // Quiz Endpoints
//    // 1. Create a new quiz.
//    @PostMapping
//    public ResponseEntity<QuizDto> create(@PathVariable Long moduleId,
//                                              @PathVariable Long lessonId,
//                                              @RequestBody QuizDto quizDto) {
//        QuizDto createdQuiz = quizService.createQuiz(moduleId, lessonId, quizDto);
//        return new ResponseEntity<>(createdQuiz, HttpStatus.CREATED);
//    }
//    // 2. Retrieve one quiz.
//    @GetMapping("/{quizId}")
//    public ResponseEntity<QuizDto> getQuiz(@PathVariable Long moduleId,
//                                           @PathVariable Long lessonId,
//                                           @PathVariable Long quizId) {
//        QuizDto quiz = quizService.findQuiz(moduleId, lessonId, quizId);
//        return ResponseEntity.ok(quiz);
//    }
//    // 3. Retrieve all quizzes.
//    @GetMapping
//    public ResponseEntity<List<QuizDto>> getAll(@PathVariable Long moduleId,
//                                                @PathVariable Long lessonId) {
//        List<QuizDto> quizzes = quizService.findAllQuizzes(moduleId, lessonId);
//        return ResponseEntity.ok(quizzes);
//    }
//    // 4. Update quiz.
//    @PutMapping("/{quizId}")
//    public ResponseEntity<QuizDto> update(@PathVariable Long moduleId,
//                                          @PathVariable Long lessonId,
//                                          @PathVariable Long quizId,
//                                          @RequestBody QuizDto quizDto) {
//        QuizDto updatedQuiz = quizService.updateQuiz(moduleId, lessonId, quizId, quizDto);
//        return ResponseEntity.ok(updatedQuiz);
//    }
//    // 5. Delete quiz.
//    @DeleteMapping("/{quizId}")
//    public ResponseEntity<Void> delete(@PathVariable Long moduleId,
//                                       @PathVariable Long lessonId,
//                                       @PathVariable Long quizId) {
//        quizService.deleteQuiz(moduleId, lessonId, quizId);
//        return ResponseEntity.noContent().build();
//    }
}