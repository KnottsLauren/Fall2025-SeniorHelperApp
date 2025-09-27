package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.QuizDto;
import edu.fscj.cop3024c.seniorhelper.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/modules/{moduleId}/lessons/{lessonId}/quizzes")
public class QuizController {
    @Autowired
    private QuizService quizService;
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }
    // Quiz Endpoints
    // 1. Retrieve existing quizzes
//    @GetMapping("/{quizId}")
//    public ResponseEntity<QuizDto> getQuiz(@PathVariable Long moduleId,
//                                           @PathVariable Long lessonId,
//                                           @PathVariable Long quizId) {
//        //QuizDto findQuiz = quizService.findQuizById(quizId);
//        //return ResponseEntity.ok(findQuiz);
//    }
//    @PostMapping
//    public ResponseEntity<QuizDto> createQuiz
}
